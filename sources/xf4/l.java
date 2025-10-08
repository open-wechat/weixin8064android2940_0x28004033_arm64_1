package xf4;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes9.dex */
public abstract class l {
    public static void a(Context context, com.tencent.mm.ui.widget.dialog.g0 g0Var) {
        Intent intent = new Intent();
        intent.putExtra("launch_from_remittance", true);
        intent.putExtra("enter_scene_address", 4);
        oq4.l.o(context, "address", ".ui.WalletSelectAddrUI", intent, 6, false);
        if (g0Var != null) {
            g0Var.dismiss();
        }
    }

    public static com.tencent.mm.ui.widget.dialog.g0 b(Context context, String str, String str2, String str3, boolean z16, int i16, tw4.a1 a1Var, DialogInterface.OnClickListener onClickListener) {
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return null;
        }
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.A = false;
        aVar.B = true;
        aVar.f198339w = c05.b.a(context).getString(R.string.sg);
        aVar.F = onClickListener;
        aVar.f198315a = str;
        View viewInflate = View.inflate(context, R.layout.d53, null);
        EditText editText = (EditText) viewInflate.findViewById(R.id.d98);
        if (!x8.K0(str2)) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            float textSize = editText.getTextSize();
            ((w90.e) xVar).getClass();
            editText.append(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str2, textSize));
        }
        ((TextView) viewInflate.findViewById(R.id.ob5)).setVisibility(8);
        if (!x8.K0(str3)) {
            editText.setHint(str3);
        }
        aVar.f198338v = c05.b.a(context).getString(R.string.x1);
        aVar.E = new b(a1Var, editText, context);
        aVar.Z = false;
        if (i16 > 0) {
            a45.f fVarB = a45.f.b(editText);
            fVarB.f1004f = 0;
            fVarB.f1003e = i16;
            fVarB.d(null);
        }
        aVar.L = viewInflate;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
        boolean z17 = context instanceof MMActivity;
        if (z17) {
            ((MMActivity) context).addDialog(g0Var);
        }
        if (z17) {
            viewInflate.postDelayed(new c(z16, editText, context), 200L);
        }
        return g0Var;
    }
}
