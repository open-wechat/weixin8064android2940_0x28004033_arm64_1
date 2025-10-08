package sb2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* loaded from: classes3.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f354609d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f354610e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f354611f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354612g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f354613h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ od2.b2 f354614i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(Context context, Bitmap bitmap, f0 f0Var, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.f0 f0Var2, od2.b2 b2Var) {
        super(0);
        this.f354609d = context;
        this.f354610e = bitmap;
        this.f354611f = f0Var;
        this.f354612g = h0Var;
        this.f354613h = f0Var2;
        this.f354614i = b2Var;
    }

    @Override // di5.a
    public Object invoke() throws Exception {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f354609d.getResources(), this.f354610e);
        f0 f0Var = this.f354611f;
        bitmapDrawable.setBounds(0, 0, f0Var.q(), f0Var.q());
        y45.n nVar = new y45.n(bitmapDrawable, 1);
        kotlin.jvm.internal.h0 h0Var = this.f354612g;
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = (com.tencent.mm.pluginsdk.ui.span.d0) h0Var.f292782d;
        kotlin.jvm.internal.f0 f0Var2 = this.f354613h;
        int i16 = f0Var2.f292775d;
        y45.n[] nVarArr = (y45.n[]) d0Var.getSpans(i16, i16 + 1, y45.n.class);
        if (nVarArr != null) {
            for (y45.n nVar2 : nVarArr) {
                ((com.tencent.mm.pluginsdk.ui.span.d0) h0Var.f292782d).removeSpan(nVar2);
            }
        }
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var2 = (com.tencent.mm.pluginsdk.ui.span.d0) h0Var.f292782d;
        int i17 = f0Var2.f292775d;
        d0Var2.b(nVar, i17, i17 + 1, 33);
        od2.b2 b2Var = this.f354614i;
        b2Var.f318002e.b((CharSequence) h0Var.f292782d);
        b2Var.f318002e.invalidate();
        return oh5.f0.f319900a;
    }
}
