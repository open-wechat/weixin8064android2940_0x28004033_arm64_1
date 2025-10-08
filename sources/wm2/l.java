package wm2;

import android.content.Intent;

/* loaded from: classes2.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f393618d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f393619e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, n nVar) {
        super(0);
        this.f393618d = str;
        this.f393619e = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f393618d);
        oq4.l.j(this.f393619e.f393626d, "webview", ".ui.tools.WebViewUI", intent, null);
        return oh5.f0.f319900a;
    }
}
