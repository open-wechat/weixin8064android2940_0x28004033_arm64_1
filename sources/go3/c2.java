package go3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import tw4.u7;

/* loaded from: classes6.dex */
public final class c2 implements so4.a {
    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) {
        String string;
        if (strArr != null && kotlin.jvm.internal.o.b("//scan", strArr[0]) && kotlin.jvm.internal.o.b("showDebug", strArr[1]) && strArr.length > 2) {
            r4.M("ScanDebug").putBoolean("scan_debug_show_debug_view", x8.O(strArr[2], 0) == 1);
            return true;
        }
        if (strArr != null && kotlin.jvm.internal.o.b("//scan", strArr[0]) && kotlin.jvm.internal.o.b("clearSearch", strArr[1]) && strArr.length > 1) {
            r4 r4VarH = r4.H(nt0.w1.s() + "__image_gallery_search_preview_slot_mmkv_key__");
            if (r4VarH != null) {
                r4VarH.d();
            }
            return true;
        }
        if (strArr != null && kotlin.jvm.internal.o.b("//scan", strArr[0]) && kotlin.jvm.internal.o.b("clearConfig", strArr[1]) && strArr.length > 1) {
            r4 r4VarH2 = r4.H(nt0.w1.s() + "_scan_config_mmkv");
            if (r4VarH2 != null) {
                r4VarH2.d();
            }
            return true;
        }
        if (strArr != null && kotlin.jvm.internal.o.b("//scan", strArr[0]) && kotlin.jvm.internal.o.b("wordDetect", strArr[1]) && strArr.length > 1) {
            x8.O(strArr[2], 1);
            Boolean bool = com.tencent.mm.plugin.scanner.j1.f149414a;
            return true;
        }
        if (strArr != null && kotlin.jvm.internal.o.b("//scan", strArr[0]) && kotlin.jvm.internal.o.b("loadLocalSo", strArr[1]) && strArr.length > 2) {
            r4.M("ScanDebug").putBoolean("loadSoFromSDCard", x8.O(strArr[2], 0) == 1);
            u7.makeText(context, oa.b.SUCCESS, 0).show();
            return true;
        }
        if (strArr != null && kotlin.jvm.internal.o.b("//scan", strArr[0]) && kotlin.jvm.internal.o.b("loadLocalConfig", strArr[1]) && strArr.length > 2) {
            r4 r4VarM = r4.M("ScanDebug");
            if (kotlin.jvm.internal.o.b(strArr[2], "null")) {
                r4VarM.putString("debugFFEngineConfig", "");
                u7.makeText(context, "cancel success", 0).show();
                return true;
            }
            if (w6.k(strArr[2])) {
                r4VarM.putString("debugFFEngineConfig", w6.N(strArr[2]));
                u7.makeText(context, oa.b.SUCCESS, 0).show();
                return true;
            }
            u7.makeText(context, "config file not exist", 0).show();
            r4VarM.getClass();
            return false;
        }
        if (strArr != null && kotlin.jvm.internal.o.b("//scan", strArr[0]) && kotlin.jvm.internal.o.b("skipFrame", strArr[1]) && strArr.length >= 2) {
            r4.M("ScanDebug").putInt("skipFrame", x8.O(strArr[2], -1));
            u7.makeText(context, oa.b.SUCCESS, 0).show();
            return true;
        }
        if (strArr != null && kotlin.jvm.internal.o.b("//scan", strArr[0]) && kotlin.jvm.internal.o.b("serverDetect", strArr[1]) && strArr.length >= 2) {
            r4.M("ScanDebug").putBoolean("serverDetect", x8.O(strArr[2], 0) == 1);
            u7.makeText(context, oa.b.SUCCESS, 0).show();
            return true;
        }
        if (strArr != null && kotlin.jvm.internal.o.b("//scan", strArr[0]) && kotlin.jvm.internal.o.b("localDetect", strArr[1]) && strArr.length >= 2) {
            r4.M("ScanDebug").putBoolean("localDetect", x8.O(strArr[2], 1) == 1);
            u7.makeText(context, oa.b.SUCCESS, 0).show();
            return true;
        }
        if (strArr != null && kotlin.jvm.internal.o.b("//scan", strArr[0]) && kotlin.jvm.internal.o.b("disableMerge", strArr[1]) && strArr.length >= 2) {
            r4.M("ScanDebug").putBoolean("disableMerge", x8.O(strArr[2], 0) == 1);
            u7.makeText(context, oa.b.SUCCESS, 0).show();
            return true;
        }
        if (strArr != null && kotlin.jvm.internal.o.b("//scan", strArr[0]) && kotlin.jvm.internal.o.b("xnet", strArr[1]) && strArr.length >= 2) {
            r4.M("ScanDebug").putBoolean("useXNet", x8.O(strArr[2], 0) == 1);
            u7.makeText(context, oa.b.SUCCESS, 0).show();
            return true;
        }
        if (strArr == null || !kotlin.jvm.internal.o.b("//scan", strArr[0]) || strArr.length < 2 || !kotlin.jvm.internal.o.b("dump", strArr[1])) {
            return false;
        }
        String str2 = "\u626b\u7801\n" + gc5.g0.P.c() + "\n\n\u56fe\u7247\u8bc6\u522b\n" + gc5.g0.Q.c();
        if (context == null || (string = context.getString(R.string.f46330sr)) == null) {
            string = "";
        }
        tw4.e1.x(context, str2, "", string, new b2(context, str2));
        return true;
    }
}
