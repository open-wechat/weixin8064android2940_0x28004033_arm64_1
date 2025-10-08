package qi2;

import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class t extends z12.g {

    /* renamed from: f, reason: collision with root package name */
    public final int f337430f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j0 f337431g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(j0 j0Var, AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
        this.f337431g = j0Var;
        this.f337430f = 1;
    }

    @Override // z12.g
    public void b(com.tencent.mm.ui.widget.dialog.i1 bottomSheet) {
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        bottomSheet.f198461i = new r(this);
        bottomSheet.f198469q = new s(this);
    }

    @Override // z12.g
    public void c(com.tencent.mm.ui.widget.dialog.i1 bottomSheet) {
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
    }

    @Override // z12.g
    public void f() {
        j0 j0Var = this.f337431g;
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
        return this.f337430f;
    }
}
