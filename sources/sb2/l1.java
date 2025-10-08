package sb2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* loaded from: classes3.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f354514d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f354515e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o1 f354516f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.ui.span.d0 f354517g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f354518h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ od2.b2 f354519i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(Context context, Bitmap bitmap, o1 o1Var, com.tencent.mm.pluginsdk.ui.span.d0 d0Var, int i16, od2.b2 b2Var) {
        super(0);
        this.f354514d = context;
        this.f354515e = bitmap;
        this.f354516f = o1Var;
        this.f354517g = d0Var;
        this.f354518h = i16;
        this.f354519i = b2Var;
    }

    @Override // di5.a
    public Object invoke() throws Exception {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f354514d.getResources(), this.f354515e);
        o1 o1Var = this.f354516f;
        bitmapDrawable.setBounds(0, 0, ((Number) ((oh5.n) o1Var.f354550j).getValue()).intValue(), ((Number) ((oh5.n) o1Var.f354550j).getValue()).intValue());
        y45.n nVar = new y45.n(bitmapDrawable, 1);
        int i16 = this.f354518h;
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = this.f354517g;
        d0Var.b(nVar, i16, i16 + 1, 33);
        od2.b2 b2Var = this.f354519i;
        b2Var.f318002e.b(d0Var);
        b2Var.f318002e.invalidate();
        return oh5.f0.f319900a;
    }
}
