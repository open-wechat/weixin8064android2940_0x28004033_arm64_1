package l93;

import com.tencent.mm.plugin.multitask.ui.floatball.MultiTaskNewFloatBallView;
import oh5.f0;

/* loaded from: classes9.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f296873d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f296874e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f296875f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar, float f16, float f17) {
        super(0);
        this.f296873d = tVar;
        this.f296874e = f16;
        this.f296875f = f17;
    }

    @Override // di5.a
    public Object invoke() {
        d dVar;
        MultiTaskNewFloatBallView multiTaskNewFloatBallView;
        t tVar = this.f296873d;
        if (tVar.p() && (dVar = tVar.f296882d) != null && (multiTaskNewFloatBallView = dVar.f296846a) != null) {
            float f16 = this.f296875f;
            c cVar = new c(dVar, f16);
            u83.t tVar2 = multiTaskNewFloatBallView.f141728g;
            if (tVar2 != null) {
                tVar2.h(true, cVar, this.f296874e, f16);
            }
        }
        return f0.f319900a;
    }
}
