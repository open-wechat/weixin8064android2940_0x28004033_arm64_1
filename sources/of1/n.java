package of1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.y0;

/* loaded from: classes7.dex */
public final class n extends androidx.activity.g {

    /* renamed from: a */
    public final /* synthetic */ o f319292a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar) {
        super(true);
        this.f319292a = oVar;
    }

    @Override // androidx.activity.g
    public void handleOnBackPressed() {
        m2.j("MicroMsg.BizAudioFloatBallAnimationUICWrapper", "handleOnBackPressed", null);
        kotlinx.coroutines.l.d(y0.b(), null, null, new m(this.f319292a, null), 3, null);
    }
}
