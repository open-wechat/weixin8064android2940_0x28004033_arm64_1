package vk4;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f383992a = new HashMap();

    public static void a(Context context, String str, DialogInterface.OnClickListener onClickListener) {
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.A = false;
        aVar.S = 3;
        aVar.f198315a = context.getString(R.string.l6s);
        if (!x8.K0(str)) {
            aVar.C = true;
            aVar.f198336t = str;
        }
        aVar.f198322f = true;
        aVar.f198320d = context.getString(R.string.l6r);
        aVar.f198338v = context.getString(R.string.f46478x1);
        aVar.W = context.getResources().getColor(R.color.f36137vo);
        aVar.E = onClickListener;
        aVar.f198339w = context.getString(R.string.f46319sg);
        r4 r4VarH = r4.H("key_webview_menu_haokan");
        if (r4VarH.i("show_first_tips", true)) {
            r4VarH.C("show_first_tips", false);
            aVar.f198317b = context.getString(R.string.l6q);
        }
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
    }
}
