package sb2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* loaded from: classes3.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f354524d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f354525e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o0 f354526f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ oh5.l f354527g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.ui.span.d0 f354528h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ od2.b2 f354529i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(Context context, Bitmap bitmap, o0 o0Var, oh5.l lVar, com.tencent.mm.pluginsdk.ui.span.d0 d0Var, od2.b2 b2Var) {
        super(0);
        this.f354524d = context;
        this.f354525e = bitmap;
        this.f354526f = o0Var;
        this.f354527g = lVar;
        this.f354528h = d0Var;
        this.f354529i = b2Var;
    }

    @Override // di5.a
    public Object invoke() throws Exception {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f354524d.getResources(), this.f354525e);
        o0 o0Var = this.f354526f;
        bitmapDrawable.setBounds(0, 0, ((Number) ((oh5.n) o0Var.f354547j).getValue()).intValue(), ((Number) ((oh5.n) o0Var.f354547j).getValue()).intValue());
        y45.n nVar = new y45.n(bitmapDrawable, 1);
        oh5.l lVar = this.f354527g;
        int iIntValue = ((Number) lVar.f319907d).intValue();
        int iIntValue2 = ((Number) lVar.f319908e).intValue();
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = this.f354528h;
        y45.n[] nVarArr = (y45.n[]) d0Var.getSpans(iIntValue, iIntValue2, y45.n.class);
        if (nVarArr != null) {
            for (y45.n nVar2 : nVarArr) {
                d0Var.removeSpan(nVar2);
            }
        }
        d0Var.b(nVar, iIntValue, iIntValue2, 33);
        od2.b2 b2Var = this.f354529i;
        b2Var.f318002e.b(d0Var);
        b2Var.f318002e.invalidate();
        return oh5.f0.f319900a;
    }
}
