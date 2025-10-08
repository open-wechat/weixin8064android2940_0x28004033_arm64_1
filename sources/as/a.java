package as;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import rg0.j1;

@cv4.b
/* loaded from: classes6.dex */
public class a extends bv4.w implements bs.v {
    public boolean aa(String str, int i16) {
        List list = com.tencent.mm.pluginsdk.ui.tools.f.f181155a;
        return str != null ? ((Boolean) j1.u().d().l(i16 + 274576 + str.hashCode(), Boolean.FALSE)).booleanValue() : ((Boolean) j1.u().d().l(i16 + 274576, Boolean.FALSE)).booleanValue();
    }

    public boolean da(String str, String str2) {
        List list = com.tencent.mm.pluginsdk.ui.tools.f.f181155a;
        Context context = a3.f181960a;
        r6 r6Var = new r6(z7.a(str == null ? "" : str));
        m2.j("MicroMsg.AppChooserIntentUtil", "ifHasDefaultThirdAppAndCanOpenIt - path:%s, isExisted:%b, size:%d fileExt: %s", str, Boolean.valueOf(r6Var.m()), Long.valueOf(r6Var.z()), str2);
        if (!r6Var.m()) {
            m2.e("MicroMsg.AppChooserIntentUtil", "ifHasDefaultThirdAppAndCanOpenIt - Cannot open file not existed!", null);
            return false;
        }
        String strG = com.tencent.mm.pluginsdk.ui.tools.f.g(str2);
        String strF = com.tencent.mm.pluginsdk.ui.tools.f.f(strG, 0);
        if (strF.equals("com.baidu.searchbox")) {
            com.tencent.mm.pluginsdk.ui.tools.f.a(strG, 0);
            strF = "";
        }
        if (strF.equals("")) {
            return false;
        }
        m2.j("MicroMsg.AppChooserIntentUtil", "ifHasDefaultThirdAppAndCanOpenIt - User exist always config, package is %s", strF);
        if ("com.tencent.mtt".equals(strF)) {
            m2.j("MicroMsg.AppChooserIntentUtil", "ifHasDefaultThirdAppAndCanOpenIt - open file by qb(default)", null);
            return false;
        }
        Intent intentB = com.tencent.mm.pluginsdk.ui.tools.f.b(context, strG, str);
        intentB.setPackage(strF);
        if (x8.I0(context, intentB, false, false)) {
            m2.j("MicroMsg.AppChooserIntentUtil", "ifHasDefaultThirdAppAndCanOpenIt - Always package support mimeType %s", strG);
            return true;
        }
        m2.j("MicroMsg.AppChooserIntentUtil", "ifHasDefaultThirdAppAndCanOpenIt - Always package do not support mimeType %s", strG);
        return false;
    }

    public void fa(Activity activity, String str, String str2, int i16) {
        com.tencent.mm.pluginsdk.ui.tools.f.k(activity, 0L, "", str, str2, "", i16);
    }

    public boolean ga(String str, String str2, int i16) {
        return com.tencent.mm.pluginsdk.ui.tools.f.l(0L, "", false, str, str2, "", i16, null, true);
    }

    public boolean ma(Activity activity, String str, String str2, int i16) {
        com.tencent.mm.pluginsdk.ui.tools.f.n(activity, str, str2, i16, 0);
        return true;
    }

    public boolean sa(Context context, Intent intent) {
        List list = com.tencent.mm.pluginsdk.ui.tools.f.f181155a;
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/tools/AppChooserIntentUtil", "startDefaultPkgSafely", "(Landroid/content/Context;Landroid/content/Intent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/pluginsdk/ui/tools/AppChooserIntentUtil", "startDefaultPkgSafely", "(Landroid/content/Context;Landroid/content/Intent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        } catch (ActivityNotFoundException e16) {
            m2.n("MicroMsg.AppChooserIntentUtil", e16, "", new Object[0]);
            return false;
        }
    }
}
