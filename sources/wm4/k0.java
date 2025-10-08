package wm4;

import com.tencent.mm.xeffect.IWeEffectCallback;

/* loaded from: classes3.dex */
public final class k0 implements IWeEffectCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f393807a;

    public k0(l0 l0Var) {
        this.f393807a = l0Var;
    }

    @Override // com.tencent.mm.xeffect.IWeEffectCallback
    public void a(int i16, int i17, int i18, int i19) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGestureRenderEffect", "#onAnimationStateChange status=" + i16 + " playedTime=" + i17 + " maxPlayTime=" + i18 + " instanceId=" + i19, null);
        if (i16 == 1) {
            l0 l0Var = this.f393807a;
            long j16 = l0Var.f393847f;
            if (j16 != 0) {
                lc0.y yVar = l0Var.f393843b;
                if (yVar != null) {
                    ((k4) yVar).A(j16, null);
                }
                l0Var.f393847f = 0L;
                di5.a aVar = l0Var.f393849h;
                if (aVar != null) {
                    aVar.invoke();
                }
                l0Var.f393849h = null;
            }
        }
    }
}
