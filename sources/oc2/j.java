package oc2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import oq4.l;
import qb2.dd;
import qb2.e2;
import qb2.e4;
import qb2.f2;
import qb2.q;
import qc0.s;
import tw4.e1;
import wq4.su1;
import yc2.a3;
import yc2.p0;

/* loaded from: classes.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k f317854d;

    public j(k kVar) {
        this.f317854d = kVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/FinderLiveMusicInfoPanel$fillMusicPanel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k kVar = this.f317854d;
        su1 su1Var = kVar.f317855h;
        boolean z16 = false;
        if (su1Var != null) {
            int integer = su1Var.getInteger(0);
            dd ddVarV0 = kVar.f317856i.V0();
            if (ddVarV0 != null) {
                e4 e4Var = (e4) ddVarV0;
                Context context = kVar.f111732d;
                o.g(context, "context");
                boolean zAa = ((d80.j) ((s) n0.c(s.class))).aa(context, "com.tencent.qqmusic", "CBD27CD7C861227D013A25B2D10F0799");
                String str = e4Var.f334293d;
                m2.j(str, "goQQMusic isInstalled:" + zAa + " songId:" + integer + " songmid:0", null);
                if (zAa) {
                    e1.z(context, context.getResources().getString(R.string.f3a, context.getResources().getString(R.string.f0p)), "", context.getResources().getString(R.string.x1), context.getResources().getString(R.string.sg), new e2(integer, 0, e4Var, context), new f2(e4Var));
                } else {
                    m2.j(str, "goQQMusic download", null);
                    Intent intent = new Intent();
                    intent.putExtra("rawUrl", "https://y.qq.com/m/download.html");
                    intent.putExtra("showShare", false);
                    l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
                }
            }
        }
        p0 p0Var = (p0) n0.c(p0.class);
        a3[] a3VarArr = a3.f433734d;
        p0Var.df(2);
        su1 su1Var2 = kVar.f317855h;
        if (su1Var2 != null && q.b(su1Var2)) {
            z16 = true;
        }
        su1 su1Var3 = kVar.f317855h;
        String string = su1Var3 != null ? su1Var3.getString(9) : null;
        if (string == null) {
            string = "";
        }
        k.w(kVar, 4, z16, string);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/FinderLiveMusicInfoPanel$fillMusicPanel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
