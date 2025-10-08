package c.t.m.sapp.c;

import android.content.Context;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class g {

    /* renamed from: a */
    public static String f18882a = "6.11.22";

    /* renamed from: b */
    public static g f18883b;

    /* renamed from: c */
    public Context f18884c;

    /* renamed from: d */
    public List<a> f18885d = new ArrayList();

    public g(Context context) {
        this.f18884c = context;
    }

    public static g a(Context context) {
        if (f18883b == null) {
            synchronized (g.class) {
                if (f18883b == null) {
                    f18883b = new g(context);
                }
            }
        }
        return f18883b;
    }

    public DexClassLoader b() {
        a();
        int iB = k.b(this.f18884c);
        if (iB != 6 && iB != 2) {
            System.currentTimeMillis();
            if (!k.d(this.f18884c)) {
                i.a("copy to private dir failed");
            }
        } else if (!k.c(this.f18884c)) {
            d();
        }
        if (!a(true, a("__SP_Tencent_Loc_COMP_INFO__sapp_"), q.f18908b)) {
            d();
        }
        return b.a(this.f18884c).a(a("__SP_Tencent_Loc_COMP_INFO__sapp_"), q.f18908b);
    }

    public final void c() {
        File file = new File(this.f18884c.getFilesDir(), q.f18908b);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(this.f18884c.getFilesDir(), q.f18909c);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        k.a(this.f18884c);
    }

    public void d() {
        e.a(this.f18884c).a("DCR", "goback");
        if (k.d(this.f18884c)) {
            return;
        }
        e.a(this.f18884c).a("DCR", "copy from asset failed");
    }

    public boolean a() {
        c();
        String str = f18882a;
        String strC = q.c(this.f18884c, "__Tencent_Cover_SDK_Version__sapp_", "");
        i.a("cv:" + strC + "_" + str);
        e.a(this.f18884c).a("DCV", strC + "_" + str);
        if (str.equals(strC)) {
            return false;
        }
        q.d(this.f18884c, "__Tencent_Cover_SDK_Version__sapp_", str);
        q.d(this.f18884c, "__pro_dex_load_info___sapp", "default");
        q.d(this.f18884c, "__SP_UPDATE_TencentLoc_COMP_INFO__sapp_", "");
        q.a(this.f18884c.getFilesDir().getAbsolutePath() + File.separator + "TencentLocation_sapp/UpCp");
        return false;
    }

    public boolean a(boolean z16, List<a> list, String str) {
        boolean z17;
        List<String> listA = q.a(this.f18884c, new File(this.f18884c.getFilesDir(), str));
        if (listA != null && listA.size() != 0 && list.size() != 0) {
            String strC = q.c(this.f18884c, "__bad_dex_info___sapp", "preference_default_sapp");
            List<a> listD = q.d(strC);
            if (!strC.equals("preference_default_sapp") && !listD.isEmpty() && k.a(list, listD)) {
                return false;
            }
            boolean z18 = true;
            for (a aVar : list) {
                Iterator<String> it = listA.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z17 = false;
                        break;
                    }
                    String[] strArrSplit = it.next().split(",");
                    if (strArrSplit.length == 3 && aVar.f18849c.equals(strArrSplit[0]) && String.valueOf(aVar.f18850d).equals(strArrSplit[1]) && aVar.f18851e.equals(strArrSplit[2])) {
                        z17 = true;
                        break;
                    }
                }
                if (!z17) {
                    z18 = false;
                }
            }
            return z18;
        }
        i.a("private dir files is empty");
        e.a(this.f18884c).a("DLC", "localComp file error");
        return false;
    }

    public List<a> a(String str) {
        List<a> listD = q.d(q.c(this.f18884c, str, ""));
        if (listD.size() == 0) {
            e.a(this.f18884c).a("DLC", "localComp parse error");
        }
        return listD;
    }
}
