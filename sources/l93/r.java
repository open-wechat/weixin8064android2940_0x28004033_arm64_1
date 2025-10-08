package l93;

import com.tencent.mm.plugin.multitask.ui.floatball.MultiTaskNewFloatBallView;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes9.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f296876d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f296877e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t tVar, boolean z16) {
        super(0);
        this.f296876d = tVar;
        this.f296877e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        d dVar = this.f296876d.f296882d;
        if (dVar != null && dVar.f296846a != null) {
            boolean z16 = this.f296877e;
            m2.j("MicroMsg.MultiTaskNewFloatBallContainer", "resume FloatBallView, animation:%s", Boolean.valueOf(z16));
            MultiTaskNewFloatBallView multiTaskNewFloatBallView = dVar.f296846a;
            if (multiTaskNewFloatBallView != null) {
                multiTaskNewFloatBallView.u(z16, false, null);
            }
        }
        return f0.f319900a;
    }
}
