package u70;

import android.content.Context;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f370701d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f370702e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(Context context, String str) {
        super(0);
        this.f370701d = context;
        this.f370702e = str;
    }

    @Override // di5.a
    public Object invoke() {
        Context contextN = com.tencent.mm.app.x.INSTANCE.n();
        int iHashCode = contextN != null ? contextN.hashCode() : 0;
        if (iHashCode != e1.f370461e) {
            Context context = this.f370701d;
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
            r1Var.n("\u4e0d\u518d\u663e\u793a");
            TextView textView = new TextView(context);
            textView.setText(this.f370702e);
            textView.setTextIsSelectable(true);
            textView.setGravity(8388611);
            r1Var.d(textView);
            r1Var.a(true);
            r1Var.b(x0.f370692a);
            r1Var.o();
        }
        e1.f370461e = iHashCode;
        return oh5.f0.f319900a;
    }
}
