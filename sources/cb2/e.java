package cb2;

import kotlin.jvm.internal.q;
import oh5.f0;
import v72.l0;

/* loaded from: classes3.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f f21743d;

    /* renamed from: e */
    public final /* synthetic */ boolean f21744e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, boolean z16) {
        super(0);
        this.f21743d = fVar;
        this.f21744e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f21744e;
        Boolean boolValueOf = Boolean.valueOf(z16);
        f fVar = this.f21743d;
        fVar.f21746y = boolValueOf;
        l0 l0Var = fVar.f21745x;
        if (z16) {
            l0Var.f379823l.setVisibility(0);
            if (!l0Var.f379823l.f()) {
                l0Var.f379823l.g();
            }
        } else {
            l0Var.f379823l.setVisibility(4);
            l0Var.f379823l.n();
        }
        return f0.f319900a;
    }
}
