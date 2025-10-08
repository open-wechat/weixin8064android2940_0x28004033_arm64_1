package sb2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* loaded from: classes3.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f354567d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f354568e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t0 f354569f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.ui.span.d0 f354570g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ od2.b2 f354571h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(Context context, Bitmap bitmap, t0 t0Var, com.tencent.mm.pluginsdk.ui.span.d0 d0Var, od2.b2 b2Var) {
        super(0);
        this.f354567d = context;
        this.f354568e = bitmap;
        this.f354569f = t0Var;
        this.f354570g = d0Var;
        this.f354571h = b2Var;
    }

    @Override // di5.a
    public Object invoke() throws Exception {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f354567d.getResources(), this.f354568e);
        t0 t0Var = this.f354569f;
        bitmapDrawable.setBounds(0, 0, ((Number) ((oh5.n) t0Var.f354592j).getValue()).intValue(), ((Number) ((oh5.n) t0Var.f354592j).getValue()).intValue());
        y45.n nVar = new y45.n(bitmapDrawable, 1);
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = this.f354570g;
        y45.n[] nVarArr = (y45.n[]) d0Var.getSpans(d0Var.length() - 1, d0Var.length(), y45.n.class);
        if (nVarArr != null) {
            for (y45.n nVar2 : nVarArr) {
                d0Var.removeSpan(nVar2);
            }
        }
        d0Var.b(nVar, d0Var.length() - 1, d0Var.length(), 33);
        od2.b2 b2Var = this.f354571h;
        b2Var.f318002e.b(d0Var);
        b2Var.f318002e.invalidate();
        return oh5.f0.f319900a;
    }
}
