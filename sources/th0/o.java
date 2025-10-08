package th0;

import com.tencent.mm.sdk.platformtools.m2;
import lc0.y;
import oh5.f0;
import wm4.k0;
import wm4.k4;
import wm4.l0;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f364397d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f364398e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f364399f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, int i16, long j16) {
        super(0);
        this.f364397d = qVar;
        this.f364398e = i16;
        this.f364399f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        l0 l0Var = (l0) this.f364397d.L1;
        int i16 = this.f364398e;
        if (l0Var.d(i16)) {
            long j16 = l0Var.f393847f;
            long j17 = this.f364399f;
            if (j17 != j16) {
                if (j16 != 0) {
                    y yVar = l0Var.f393843b;
                    if (yVar != null) {
                        ((k4) yVar).A(j16, null);
                    }
                    l0Var.f393847f = 0L;
                }
                l0Var.f393847f = j17;
                di5.a aVar = l0Var.f393848g;
                if (aVar != null) {
                    aVar.invoke();
                }
                l0Var.f393848g = null;
                y yVar2 = l0Var.f393843b;
                if (yVar2 != null) {
                    ((k4) yVar2).A(j17, new k0(l0Var));
                }
            }
        } else {
            m2.e("FinderLiveGestureRenderEffect", "#applyAnimationCallback effectId=" + i16 + " not match", null);
        }
        return f0.f319900a;
    }
}
