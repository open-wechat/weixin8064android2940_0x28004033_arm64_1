package com.tencent.tinker.loader.shareutil;

import com.tencent.tinker.loader.TinkerRuntimeException;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public class ShareResPatchInfo {
    public String arscBaseCrc = null;
    public String resArscMd5 = null;
    public ArrayList<String> addRes = new ArrayList<>();
    public ArrayList<String> deleteRes = new ArrayList<>();
    public ArrayList<String> modRes = new ArrayList<>();
    public HashMap<String, File> storeRes = new HashMap<>();
    public ArrayList<String> largeModRes = new ArrayList<>();
    public HashMap<String, LargeModeInfo> largeModMap = new HashMap<>();
    public HashSet<Pattern> patterns = new HashSet<>();

    public static class LargeModeInfo {
        public long crc;

        /* renamed from: md5, reason: collision with root package name */
        public String f202161md5 = null;
        public File file = null;
    }

    public static boolean checkFileInPattern(HashSet<Pattern> hashSet, String str) {
        if (hashSet.isEmpty()) {
            return false;
        }
        Iterator<Pattern> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkResPatchInfo(ShareResPatchInfo shareResPatchInfo) {
        String str;
        return (shareResPatchInfo == null || (str = shareResPatchInfo.resArscMd5) == null || str.length() != 32) ? false : true;
    }

    private static Pattern convertToPatternString(String str) {
        if (str.contains(".")) {
            str = str.replaceAll("\\.", "\\\\.");
        }
        if (str.contains("?")) {
            str = str.replaceAll("\\?", "\\.");
        }
        if (str.contains("*")) {
            str = str.replace("*", ".*");
        }
        return Pattern.compile(str);
    }

    public static void parseAllResPatchInfo(String str, ShareResPatchInfo shareResPatchInfo) throws NumberFormatException {
        if (str == null || str.length() == 0) {
            return;
        }
        String[] strArrSplit = str.split("\n");
        int i16 = 0;
        while (i16 < strArrSplit.length) {
            String str2 = strArrSplit[i16];
            if (str2 != null && str2.length() > 0) {
                if (str2.startsWith(ShareConstants.RES_TITLE)) {
                    String[] strArrSplit2 = str2.split(",", 3);
                    shareResPatchInfo.arscBaseCrc = strArrSplit2[1];
                    shareResPatchInfo.resArscMd5 = strArrSplit2[2];
                } else if (str2.startsWith(ShareConstants.RES_PATTERN_TITLE)) {
                    for (int i17 = Integer.parseInt(str2.split(":", 2)[1]); i17 > 0; i17--) {
                        i16++;
                        shareResPatchInfo.patterns.add(convertToPatternString(strArrSplit[i16]));
                    }
                } else if (str2.startsWith(ShareConstants.RES_ADD_TITLE)) {
                    for (int i18 = Integer.parseInt(str2.split(":", 2)[1]); i18 > 0; i18--) {
                        i16++;
                        shareResPatchInfo.addRes.add(strArrSplit[i16]);
                    }
                } else if (str2.startsWith(ShareConstants.RES_MOD_TITLE)) {
                    for (int i19 = Integer.parseInt(str2.split(":", 2)[1]); i19 > 0; i19--) {
                        i16++;
                        shareResPatchInfo.modRes.add(strArrSplit[i16]);
                    }
                } else if (str2.startsWith(ShareConstants.RES_LARGE_MOD_TITLE)) {
                    for (int i26 = Integer.parseInt(str2.split(":", 2)[1]); i26 > 0; i26--) {
                        i16++;
                        String[] strArrSplit3 = strArrSplit[i16].split(",", 3);
                        String str3 = strArrSplit3[0];
                        LargeModeInfo largeModeInfo = new LargeModeInfo();
                        largeModeInfo.f202161md5 = strArrSplit3[1];
                        largeModeInfo.crc = Long.parseLong(strArrSplit3[2]);
                        shareResPatchInfo.largeModRes.add(str3);
                        shareResPatchInfo.largeModMap.put(str3, largeModeInfo);
                    }
                } else if (str2.startsWith(ShareConstants.RES_DEL_TITLE)) {
                    for (int i27 = Integer.parseInt(str2.split(":", 2)[1]); i27 > 0; i27--) {
                        i16++;
                        shareResPatchInfo.deleteRes.add(strArrSplit[i16]);
                    }
                } else if (str2.startsWith(ShareConstants.RES_STORE_TITLE)) {
                    for (int i28 = Integer.parseInt(str2.split(":", 2)[1]); i28 > 0; i28--) {
                        i16++;
                        shareResPatchInfo.storeRes.put(strArrSplit[i16], null);
                    }
                }
            }
            i16++;
        }
    }

    public static void parseResPatchInfoFirstLine(String str, ShareResPatchInfo shareResPatchInfo) {
        if (str == null || str.length() == 0) {
            return;
        }
        String str2 = str.split("\n")[0];
        if (str2 == null || str2.length() <= 0) {
            throw new TinkerRuntimeException("res meta Corrupted:".concat(str));
        }
        String[] strArrSplit = str2.split(",", 3);
        shareResPatchInfo.arscBaseCrc = strArrSplit[1];
        shareResPatchInfo.resArscMd5 = strArrSplit[2];
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("resArscMd5:" + this.resArscMd5 + "\n");
        stringBuffer.append("arscBaseCrc:" + this.arscBaseCrc + "\n");
        Iterator<Pattern> it = this.patterns.iterator();
        while (it.hasNext()) {
            stringBuffer.append(ShareConstants.RES_PATTERN_TITLE + it.next() + "\n");
        }
        Iterator<String> it5 = this.addRes.iterator();
        while (it5.hasNext()) {
            stringBuffer.append("addedSet:" + it5.next() + "\n");
        }
        Iterator<String> it6 = this.modRes.iterator();
        while (it6.hasNext()) {
            stringBuffer.append("modifiedSet:" + it6.next() + "\n");
        }
        Iterator<String> it7 = this.largeModRes.iterator();
        while (it7.hasNext()) {
            stringBuffer.append("largeModifiedSet:" + it7.next() + "\n");
        }
        Iterator<String> it8 = this.deleteRes.iterator();
        while (it8.hasNext()) {
            stringBuffer.append("deletedSet:" + it8.next() + "\n");
        }
        Iterator<String> it9 = this.storeRes.keySet().iterator();
        while (it9.hasNext()) {
            stringBuffer.append("storeSet:" + it9.next() + "\n");
        }
        return stringBuffer.toString();
    }
}
