package ri0;

import android.graphics.Point;
import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f346251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f346252e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Size f346253f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Point f346254g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Size f346255h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(z0 z0Var, int i16, Size size, Point point, Size size2) {
        super(0);
        this.f346251d = z0Var;
        this.f346252e = i16;
        this.f346253f = size;
        this.f346254g = point;
        this.f346255h = size2;
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf;
        a1 a1VarB;
        a1 a1VarB2;
        z0 z0Var = this.f346251d;
        f1 f1Var = z0Var.f346295g;
        Size size = this.f346255h;
        Point point = this.f346254g;
        Size size2 = this.f346253f;
        if (f1Var == null || (a1VarB2 = f1Var.B()) == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(point.x == a1VarB2.f346105a && point.y == a1VarB2.f346106b && size.getWidth() == a1VarB2.f346107c && size.getHeight() == a1VarB2.f346108d && size2.getWidth() == a1VarB2.f346109e && size2.getHeight() == a1VarB2.f346110f);
        }
        f1 f1Var2 = z0Var.f346295g;
        if (f1Var2 != null) {
            f1Var2.R = this.f346252e;
        }
        if (f1Var2 != null && (a1VarB = f1Var2.B()) != null) {
            a1VarB.f346105a = point.x;
            a1VarB.f346106b = point.y;
            a1VarB.f346107c = size.getWidth();
            a1VarB.f346108d = size.getHeight();
            a1VarB.f346109e = size2.getWidth();
            a1VarB.f346110f = size2.getHeight();
        }
        f1 f1Var3 = z0Var.f346295g;
        if (f1Var3 != null) {
            Point point2 = new Point(0, size2.getHeight());
            Point point3 = new Point(size2.getWidth(), 0);
            f1Var3.A = point2;
            f1Var3.B = point3;
        }
        if (z0Var.f346297i == u0.f346233e) {
            z0.a(z0Var);
        }
        if (kotlin.jvm.internal.o.b(boolValueOf, Boolean.FALSE)) {
            StringBuilder sb6 = new StringBuilder("updateRenderOriginal Renderer info:");
            f1 f1Var4 = z0Var.f346295g;
            sb6.append(f1Var4 != null ? f1Var4.C() : null);
            m2.j("LiveScreenShareRender", sb6.toString(), null);
            f1 f1Var5 = z0Var.f346295g;
            if (f1Var5 != null) {
                f1Var5.P++;
            }
        }
        return oh5.f0.f319900a;
    }
}
