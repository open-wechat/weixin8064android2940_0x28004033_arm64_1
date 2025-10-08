package l90;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import bv4.w;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import java.util.Set;
import m90.h;
import rg0.j1;
import rj.k;
import vn.w0;

@cv4.b
/* loaded from: classes8.dex */
public class e extends w implements h {
    public String aa(String str, String str2) {
        return k.g((k.g(str.getBytes()) + qi1.c.h(str2, str)).getBytes());
    }

    public String da(String str) {
        return qi1.d.d(str, w0.g(true));
    }

    public String fa(String str) {
        return qi1.d.d(str, w0.c());
    }

    public String ga(String str, boolean z16) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        m2.j("MicroMsg.ShortcutUtil", "process name: %s", x8.V(a3.f181960a, Process.myPid()));
        w0.f384951a = true;
        m2.j("MicroMsg.DeviceInfo", "allowGetSensitiveDataFromSys", null);
        String strH = qi1.c.h(str, z16 ? w0.c() : w0.g(true));
        if (x8.K0(strH)) {
            return null;
        }
        return "shortcut_" + qi1.c.o(strH.getBytes());
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        Set<String> stringSet;
        super.onAccountInitialized(context);
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("app_brand_global_sp", 0);
        if (sharedPreferences == null || (stringSet = sharedPreferences.getStringSet("uin_set", new HashSet())) == null) {
            return;
        }
        if (stringSet.add("" + j1.b().h())) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.remove("uin_set");
            editorEdit.commit();
            editorEdit.putStringSet("uin_set", stringSet);
            editorEdit.commit();
        }
    }
}
