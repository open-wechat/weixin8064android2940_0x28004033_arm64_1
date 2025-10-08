package c.t.m.sapp.c;

import android.app.ActivityManager;
import android.content.Context;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class k {
    public static boolean a(Context context, int i16) {
        try {
            Iterator<ActivityManager.RunningAppProcessInfo> it = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses().iterator();
            while (it.hasNext()) {
                if (it.next().pid == i16) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static int b(Context context) {
        List<a> listD = q.d(q.c(context, "__SP_Tencent_Loc_COMP_INFO__sapp_", ""));
        int iE = e(context);
        if (iE <= 3) {
            q.d(context, "__pro_dex_load_info___sapp", "default");
        }
        if (listD.size() == 0) {
            return 0;
        }
        String strC = q.c(context, "__SP_UPDATE_TencentLoc_COMP_INFO__sapp_", "");
        if (strC == null || strC.equals("")) {
            return 1;
        }
        return a(listD, q.d(strC)) ? iE <= 3 ? 2 : 3 : iE <= 3 ? 6 : 5;
    }

    public static boolean c(Context context) {
        String strA;
        if (!q.c(context, "__SP_UPDATE_TencentLoc_COMP_SDK_VER__sapp_", "").equals(g.f18882a)) {
            return false;
        }
        String strC = q.c(context, "__SP_UPDATE_TencentLoc_COMP_INFO__sapp_", "");
        if (strC == null || strC.equals("")) {
            return false;
        }
        List<a> listD = q.d(strC);
        if (listD.isEmpty()) {
            return false;
        }
        String strC2 = q.c(context, "__bad_dex_info___sapp", "preference_default_sapp");
        List<a> listD2 = q.d(strC2);
        if (!strC2.equals("preference_default_sapp") && !listD2.isEmpty() && a(listD, listD2)) {
            return false;
        }
        byte[] bArr = new byte[2048];
        StringBuilder sb6 = new StringBuilder();
        sb6.append(context.getFilesDir().getAbsolutePath());
        String str = File.separator;
        sb6.append(str);
        sb6.append(q.f18908b);
        String string = sb6.toString();
        String str2 = context.getFilesDir().getAbsolutePath() + str + "TencentLocation_sapp/UpCp";
        ArrayList arrayList = new ArrayList();
        boolean z16 = true;
        for (a aVar : listD) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(str2);
            String str3 = File.separator;
            sb7.append(str3);
            sb7.append(aVar.f18849c);
            List<a> list = listD;
            String str4 = str2;
            if (q.b(context, sb7.toString(), string, "tmp_backup__sapp" + aVar.f18849c, aVar.f18850d, bArr)) {
                arrayList.add(aVar);
                listD = list;
                str2 = str4;
            } else {
                File file = new File(string + str3 + "tmp_backup__sapp" + aVar.f18849c);
                if (file.exists() && file.isFile()) {
                    file.delete();
                }
                listD = list;
                str2 = str4;
                z16 = false;
            }
        }
        List<a> list2 = listD;
        if (!z16) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                File file2 = new File(string + File.separator + "tmp_backup__sapp" + ((a) it.next()).f18849c);
                if (file2.exists() && file2.isFile()) {
                    file2.delete();
                }
            }
            arrayList.clear();
            return false;
        }
        if (list2.size() != arrayList.size()) {
            return false;
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            a aVar2 = (a) it5.next();
            File file3 = new File(string, aVar2.f18849c);
            if (file3.exists() && file3.isFile()) {
                file3.delete();
            }
            if (new File(string, "tmp_backup__sapp" + aVar2.f18849c).renameTo(file3) && ((strA = q.a(file3)) == null || !strA.equals(aVar2.f18851e))) {
                return false;
            }
        }
        String strA2 = q.a(arrayList);
        q.d(context, "__SP_Tencent_Loc_COMP_INFO__sapp_", strA2);
        e.a(context).a("DBC", strA2);
        return true;
    }

    public static boolean d(Context context) throws IOException {
        boolean z16;
        String strC = q.c(context);
        if (!q.a(strC)) {
            i.a("clear private dir failed");
        }
        String str = "TencentLocationComp_sapp";
        String strB = q.b(context, "TencentLocationComp_sapp" + File.separator + "comp_list");
        StringBuilder sb6 = new StringBuilder("base comp info:");
        sb6.append(strB);
        i.a(sb6.toString());
        List<a> listD = q.d(strB);
        byte[] bArr = new byte[2048];
        ArrayList arrayList = new ArrayList();
        Iterator<a> it = listD.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = true;
                break;
            }
            a next = it.next();
            StringBuilder sb7 = new StringBuilder(str);
            String str2 = File.separator;
            sb7.append(str2);
            sb7.append(next.f18849c);
            String string = sb7.toString();
            next.f18849c += ShareConstants.DEX_SUFFIX;
            String str3 = "tmp_asset__sapp" + next.f18849c;
            String str4 = str;
            Iterator<a> it5 = it;
            if (q.a(context, string, strC, str3, next.f18850d, bArr)) {
                arrayList.add(next);
                it = it5;
                str = str4;
            } else {
                File file = new File(strC + str2 + str3);
                if (file.exists() && file.isFile()) {
                    file.delete();
                }
                z16 = false;
            }
        }
        if (!z16) {
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                File file2 = new File(strC + File.separator + "tmp_asset__sapp" + ((a) it6.next()).f18849c);
                if (file2.exists() && file2.isFile()) {
                    file2.delete();
                }
            }
            return false;
        }
        if (arrayList.size() != listD.size()) {
            return false;
        }
        Iterator it7 = arrayList.iterator();
        while (it7.hasNext()) {
            a aVar = (a) it7.next();
            File file3 = new File(strC, aVar.f18849c);
            if (file3.exists() && file3.isFile()) {
                file3.delete();
            }
            new File(strC, "tmp_asset__sapp" + aVar.f18849c).renameTo(file3);
        }
        q.d(context, "__SP_Tencent_Loc_COMP_INFO__sapp_", q.a(listD));
        return true;
    }

    public static int e(Context context) {
        String strC = q.c(context, "__pro_dex_load_info___sapp", "default");
        boolean z16 = true;
        if (strC.equals("default")) {
            return 1;
        }
        try {
            String[] strArrSplit = strC.split("#");
            if (strArrSplit != null && strArrSplit.length > 0) {
                boolean z17 = true;
                for (String str : strArrSplit) {
                    String[] strArrSplit2 = str.split("&");
                    if (strArrSplit2 != null && strArrSplit2.length == 2) {
                        String str2 = strArrSplit2[1];
                        if (a(context, Integer.parseInt(strArrSplit2[0]))) {
                            z17 = false;
                        }
                    }
                }
                z16 = z17;
            }
            return z16 ? 3 : 4;
        } catch (Exception unused) {
            return 4;
        }
    }

    public static void f(Context context) throws NumberFormatException {
        String strD = q.d(context);
        if (strD == null) {
            return;
        }
        int iG = q.g();
        String strC = q.c(context, "__pro_dex_load_info___sapp", "default");
        if (strC.equals("default")) {
            q.d(context, "__pro_dex_load_info___sapp", iG + "&" + strD + "#");
            return;
        }
        try {
            String[] strArrSplit = strC.split("#");
            if (strArrSplit == null || strArrSplit.length <= 0) {
                return;
            }
            boolean z16 = false;
            for (int i16 = 0; i16 < strArrSplit.length; i16++) {
                String[] strArrSplit2 = strArrSplit[i16].split("&");
                if (strArrSplit2 != null && strArrSplit2.length == 2) {
                    String str = strArrSplit2[1];
                    Integer.parseInt(strArrSplit2[0]);
                    if (strD.equals(str)) {
                        strArrSplit[i16] = iG + "&" + strD;
                        z16 = true;
                    }
                }
            }
            String str2 = "";
            for (String str3 : strArrSplit) {
                str2 = str2 + str3 + "#";
            }
            if (!z16) {
                str2 = str2 + iG + "&" + strD + "#";
            }
            q.d(context, "__pro_dex_load_info___sapp", str2);
        } catch (Exception unused) {
        }
    }

    public static void a(Context context) {
        try {
            File file = new File(context.getFilesDir(), q.f18909c);
            if (!file.exists()) {
                file.mkdirs();
            }
            if (file.canRead() && file.canWrite() && file.canExecute()) {
                e.b().a("DMK", "ods:ok");
                return;
            }
            boolean readable = file.setReadable(true);
            e.b().a("DMK", "ods:" + file.setWritable(true) + "_" + readable + "_" + file.setExecutable(true));
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.canRead() && file2.canWrite() && file2.canExecute()) {
                    e.b().a("DMK", "ofs:ok");
                } else {
                    e.b().a("DMK", "ofs:" + file2.setWritable(true) + "_" + file2.setReadable(true) + "_" + file2.setExecutable(true));
                }
            }
        } catch (Throwable th6) {
            e.b().a("DMK", "exp:" + th6.toString());
        }
    }

    public static boolean a(List<a> list, List<a> list2) {
        boolean z16;
        boolean z17 = true;
        for (a aVar : list) {
            if (!aVar.f18849c.contains(ShareConstants.DEX_SUFFIX)) {
                aVar.f18849c += ShareConstants.DEX_SUFFIX;
            }
            Iterator<a> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = false;
                    break;
                }
                a next = it.next();
                if (!next.f18849c.contains(ShareConstants.DEX_SUFFIX)) {
                    next.f18849c += ShareConstants.DEX_SUFFIX;
                }
                if (aVar.f18849c.equals(next.f18849c) && aVar.f18850d == next.f18850d && aVar.f18851e.equals(next.f18851e)) {
                    z16 = true;
                    break;
                }
            }
            if (!z16) {
                z17 = false;
            }
        }
        return z17;
    }
}
