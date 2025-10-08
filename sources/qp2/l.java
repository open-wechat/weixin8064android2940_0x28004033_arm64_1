package qp2;

import android.app.Activity;
import android.content.Intent;
import oh5.f0;
import wq4.xy0;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f338756d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xy0 f338757e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f338758f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Activity activity, xy0 xy0Var, int i16) {
        super(1);
        this.f338756d = activity;
        this.f338757e = xy0Var;
        this.f338758f = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            String string = this.f338757e.getString(3);
            Activity context = this.f338756d;
            kotlin.jvm.internal.o.g(context, "context");
            if (!(string == null || string.length() == 0)) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", string);
                oq4.l.n(context, "webview", ".ui.tools.WebViewUI", intent, this.f338758f);
            }
        }
        return f0.f319900a;
    }
}
