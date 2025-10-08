package com.tencent.mm.vfs;

import android.content.Context;
import android.util.Pair;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@cv4.b
/* loaded from: classes10.dex */
public final class h7 extends bv4.w {
    @Override // bv4.w
    public void onAccountInitialized(Context context) throws JSONException, IOException {
        Set set;
        Set set2;
        Set set3;
        Set set4;
        Set set5;
        String strGroup;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.i1.f182132a = g7.f199649a;
        b3 b3Var = a3.f199467a;
        b3Var.getClass();
        t2 t2Var = new t2(b3Var, true);
        List listA = q7.a(false);
        String strD = e8.d(b3Var.c(), "account");
        String strD2 = e8.d(b3Var.c(), "accountSalt");
        ArrayList arrayList = (ArrayList) listA;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (((String) pair.first).equals(strD) || ((String) pair.first).equals("ee1da3ae2100e09165c2e52382cfe79f") || ((String) pair.first).equals(strD2) || ((String) pair.second).equals(strD2)) {
                it.remove();
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("VFS.VFSStrategy", " * Other account pair: %s / %s", pair.first, pair.second);
            }
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            String[] strArr = new String[size];
            for (int i16 = 0; i16 < size; i16++) {
                Pair pair2 = (Pair) arrayList.get(i16);
                strArr[i16] = ((String) pair2.first) + '|' + ((String) pair2.second) + '|' + ((String) pair2.second);
                StringBuilder sb6 = new StringBuilder(" * Other account env: ");
                sb6.append(strArr[i16]);
                com.tencent.mm.sdk.platformtools.m2.j("VFS.VFSStrategy", sb6.toString(), null);
            }
            t2Var.f199865a.f199800e.put("accountOtherList", strArr);
            t2Var.f199866b = true;
        }
        a0[] a0VarArr = new a0[16];
        for (int i17 = 0; i17 < 16; i17++) {
            a0VarArr[i17] = new DeleteAllFileSystem(new NativeFileSystem(w.f199905a[i17]));
        }
        t2Var.c("@CleanRubbish", new MaintenanceGroup(a0VarArr));
        Pattern patternCompile = Pattern.compile("[0-9a-f]{32}(temp[0-9]+)?");
        try {
            Iterable<x1> list = new NativeFileSystem("${sdFrom}/MicroMsg").b(a3.f199467a.c()).list("");
            if (list == null) {
                list = Collections.emptyList();
            }
            ArrayList arrayList2 = new ArrayList();
            for (x1 x1Var : list) {
                boolean z16 = x1Var.f199922f;
                String str = x1Var.f199918b;
                if (z16) {
                    Matcher matcher = patternCompile.matcher(str);
                    if (matcher.matches() && (((strGroup = matcher.group(1)) != null && !strGroup.isEmpty()) || q7.f199829c)) {
                        arrayList2.add(new DeleteAllFileSystem(new NativeFileSystem("${sdFrom}/MicroMsg/" + str)));
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                t2Var.c("@CleanAbandon", new MaintenanceGroup(arrayList2));
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("VFS.CleanRubbish", e16, "Failed installing wild account cleaner", new Object[0]);
        }
        Pattern patternCompile2 = Pattern.compile("old_org\\.chromium\\.android_webview_[0-9]+");
        try {
            Iterable<x1> list2 = new NativeFileSystem("${dataCache}").b(a3.f199467a.c()).list("");
            if (list2 == null) {
                list2 = Collections.emptyList();
            }
            ArrayList arrayList3 = new ArrayList();
            for (x1 x1Var2 : list2) {
                boolean z17 = x1Var2.f199922f;
                String str2 = x1Var2.f199918b;
                if (z17 && patternCompile2.matcher(str2).matches()) {
                    arrayList3.add(new DeleteAllFileSystem(new NativeFileSystem("${dataCache}/" + str2)));
                }
            }
            if (!arrayList3.isEmpty()) {
                t2Var.c("@CleanOldWebViewCache", new MaintenanceGroup(arrayList3));
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("VFS.CleanRubbish", e17, "Failed installing old WebView cache cleaner", new Object[0]);
        }
        QQMusicCacheCleanupFileSystem qQMusicCacheCleanupFileSystem = new QQMusicCacheCleanupFileSystem(new NativeFileSystem("${dataCache}"));
        qQMusicCacheCleanupFileSystem.a("@QQMusicCacheClean", new p4());
        t2Var.c("@QQMusicCacheClean", qQMusicCacheCleanupFileSystem);
        t2Var.c("@ApkClean", new ApkCleanupFileSystem(new NativeFileSystem("${sdTo}/MicroMsg")));
        synchronized (c1.f199534g) {
            set = c1.f199539l;
            set2 = c1.f199540m;
            set3 = c1.f199542o;
            set4 = c1.f199541n;
            set5 = c1.f199543p;
            set3.addAll(Arrays.asList(".vfs", "MicroMsg", "cache", "files", ShareConstants.SO_PATH, "code_cache"));
            c1.f199539l = Collections.unmodifiableSet(set);
            c1.f199540m = Collections.unmodifiableSet(set2);
            c1.f199542o = Collections.unmodifiableSet(set3);
            c1.f199541n = Collections.unmodifiableSet(set4);
            c1.f199543p = Collections.unmodifiableSet(set5);
            c1.f199538k = Collections.unmodifiableSet(c1.f199538k);
        }
        c1.e(t2Var, "@DiskSpace-NonAccountSdcard-", 10, new String[]{"${sdFrom}/MicroMsg", "${sdTo}/MicroMsg", "${sdToCache}"}, set, false, true);
        c1.e(t2Var, "@DiskSpace-AccountSdcard-", 11, new String[]{"${sdFrom}/MicroMsg/${account}", "${sdTo}/MicroMsg/${account}", "${sdToCache}/${account}", "${sdFrom}/MicroMsg/${accountSalt}", "${sdTo}/MicroMsg/${accountSalt}", "${sdToCache}/${accountSalt}"}, set2, false, true);
        c1.e(t2Var, "@DiskSpace-NonAccountData-", 7, new String[]{"${data}", "${dataCache}", "${data}/MicroMsg"}, set3, false, true);
        c1.e(t2Var, "@DiskSpace-FilesData-", 7, new String[]{"${data}/files"}, set5, false, true);
        c1.e(t2Var, "@DiskSpace-AccountData-", 8, new String[]{"${data}/MicroMsg/${account}", "${dataCache}/${account}"}, set4, false, false);
        Map mapC = a3.f199467a.c();
        HashSet hashSet = new HashSet();
        Object objD = e8.d(mapC, "account");
        if (objD instanceof String) {
            hashSet.add(objD);
        } else if (objD instanceof String[]) {
            hashSet.addAll(Arrays.asList((String[]) objD));
        }
        Object objD2 = e8.d(mapC, "accountSalt");
        if (objD2 instanceof String) {
            hashSet.add(objD2);
        } else if (objD2 instanceof String[]) {
            hashSet.addAll(Arrays.asList((String[]) objD2));
        }
        c1.e(t2Var, "@DiskSpace-OtherAccountSdcard-", 5, new String[]{"${sdFrom}/MicroMsg", "${sdTo}/MicroMsg", "${sdToCache}"}, hashSet, true, false);
        c1.e(t2Var, "@DiskSpace-OtherAccountData-", 9, new String[]{"${data}/MicroMsg"}, hashSet, true, false);
        t2Var.c("@MigrationStatistics", new MigrationStatistics$MigrationStatisticsFileSystem(null));
        t2Var.a(t2Var.f199868d.C);
        try {
            JSONObject jSONObject = new JSONObject(w6.N(new z7(null, null, new File(com.tencent.mm.sdk.platformtools.a3.f181960a.getFilesDir(), "vfs-statistics").getPath(), null, null).toString()));
            if (jSONObject.optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION) != 1) {
                com.tencent.mm.sdk.platformtools.m2.e("VFS.DiskFileStatistics", "Mismatched file version: " + jSONObject.optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION), null);
            } else {
                JSONArray jSONArray = jSONObject.getJSONArray("content");
                int length = jSONArray.length();
                HashMap map = new HashMap();
                for (int i18 = 0; i18 < length; i18++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i18);
                    String string = jSONObject2.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                    String string2 = jSONObject2.getString(ConstantsKinda.INTENT_LITEAPP_PATH);
                    map.put(string2 + '|' + string, new a1(string, jSONObject2.getInt("type"), jSONObject2.getInt("flags"), string2, jSONObject2.getLong("totalSize"), jSONObject2.getInt("fileCount"), jSONObject2.getInt("dirCount"), jSONObject2.getInt("maxDepth"), jSONObject2.getLong("maxFileSize"), jSONObject2.getLong("filesAge"), jSONObject2.optLong("targetSize"), jSONObject2.optLong("expireTime")));
                }
                com.tencent.mm.sdk.platformtools.m2.j("VFS.DiskFileStatistics", "Loaded statistics, count: " + map.size(), null);
                synchronized (c1.f199534g) {
                    c1.f199535h = map;
                    c1.f199537j = true;
                }
            }
        } catch (IOException | JSONException e18) {
            com.tencent.mm.sdk.platformtools.m2.n("VFS.DiskFileStatistics", e18, "Unable to load statistics", new Object[0]);
        }
        c1.i(new u0("XWalk", 13, 0, "${data}/app_xwalk_*"));
        c1.i(new v0("TBSEngine", 13, 0, "${data}/app_tbs_*"));
        c1.i(new w0("WebViewData", 13, 0, "${data}/app_webview_com_tencent_mm*"));
        c1.i(new x0("WebViewDataCache", 13, 0, "${dataCache}/webview_com_tencent_mm*"));
        c1.i(new y0("WeiXin External", 0, 0, "${sdFrom}/MicroMsg/WeiXin"));
        c1.i(new z0("@DiskSpace-NonAccountData-${data}-MISC", 7, 0, "${data}/*"));
        p3 p3Var = p3.f199810b;
        x2 x2Var = c1.f199545r;
        synchronized (p3Var) {
            if (x2Var != null) {
                p3Var.f199811a.add(x2Var);
            }
        }
    }
}
