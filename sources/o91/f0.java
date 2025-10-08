package o91;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes6.dex */
public final class f0 implements bd1.c {

    /* renamed from: a */
    public final /* synthetic */ i0 f317387a;

    public f0(i0 i0Var) {
        this.f317387a = i0Var;
    }

    @Override // bd1.c
    public final void a(String str) {
        Context context = this.f317387a.getContext();
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("forceHideShare", true);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
