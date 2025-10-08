package l93;

import com.tencent.mm.plugin.multitask.ui.floatball.MultiTaskNewFloatBallView;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes9.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t f296865d;

    /* renamed from: e */
    public final /* synthetic */ Boolean f296866e;

    /* renamed from: f */
    public final /* synthetic */ Boolean f296867f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(t tVar, Boolean bool, Boolean bool2) {
        super(0);
        this.f296865d = tVar;
        this.f296866e = bool;
        this.f296867f = bool2;
    }

    @Override // di5.a
    public Object invoke() {
        d dVar;
        t tVar = this.f296865d;
        if (tVar.p() && (dVar = tVar.f296882d) != null) {
            Boolean bool = this.f296866e;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            Boolean bool2 = this.f296867f;
            boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
            if (dVar.f296846a != null) {
                m2.j("MicroMsg.MultiTaskNewFloatBallContainer", "hide MultiTaskFloatBallView, transAnim:" + zBooleanValue + ", alphaAnim:" + zBooleanValue2, null);
                MultiTaskNewFloatBallView multiTaskNewFloatBallView = dVar.f296846a;
                if (multiTaskNewFloatBallView != null) {
                    multiTaskNewFloatBallView.p(zBooleanValue, zBooleanValue2, null);
                }
            }
        }
        return f0.f319900a;
    }
}
