package qi2;

import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.assist.r7;
import java.util.Arrays;
import qo4.w1;
import wq4.om2;

/* loaded from: classes2.dex */
public final class i0 extends z12.g {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j0 f337335f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(j0 j0Var, AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
        this.f337335f = j0Var;
    }

    @Override // z12.g
    public void e(com.tencent.mm.ui.widget.dialog.i1 bottomSheet) {
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        ((com.tencent.mm.pluginsdk.forward.m) ((w1) bv4.n0.c(w1.class))).getClass();
        com.tencent.mm.pluginsdk.forward.m mVar = new com.tencent.mm.pluginsdk.forward.m();
        boolean z16 = !(this instanceof t);
        j0 j0Var = this.f337335f;
        if (z16) {
            bottomSheet.f198464n = new d0(mVar, j0Var, bottomSheet);
        }
        om2 om2VarC3 = j0.C3(j0Var);
        if (om2VarC3 != null) {
            bottomSheet.f198477u = new g0(mVar, j0Var, om2VarC3);
        }
        bottomSheet.f198479v = new h0(mVar, bottomSheet);
    }

    @Override // z12.g
    public void f() {
        j0 j0Var = this.f337335f;
        m mVar = j0Var.f337346d;
        long jM = mVar != null ? mVar.m() : 0L;
        Activity context = j0Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        String str = String.format("https://weixin110.qq.com/security/readtemplate?t=weixin_report/w_type&scene=%d&id=%s", Arrays.copyOf(new Object[]{85, ah0.v.t(jM)}, 2));
        kotlin.jvm.internal.o.f(str, "format(...)");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // z12.g
    public int g() {
        return 0;
    }

    @Override // z12.g
    public void p() {
        j0 j0Var = this.f337335f;
        om2 om2VarC3 = j0.C3(j0Var);
        if (om2VarC3 != null) {
            r7.f97042a.r(j0Var.getContext(), om2VarC3, (56 & 4) != 0 ? false : true, (56 & 8) != 0 ? false : false, (56 & 16) != 0 ? null : null, (56 & 32) != 0 ? null : null);
        }
    }

    @Override // z12.g
    public void r() {
        j0 j0Var = this.f337335f;
        om2 om2VarC3 = j0.C3(j0Var);
        if (om2VarC3 != null) {
            r7.f97042a.t(j0Var.getContext(), om2VarC3, true);
        }
    }
}
