package ei0;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.trtc.TRTCCloud;

/* loaded from: classes3.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f221479d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(v0 v0Var) {
        super(0);
        this.f221479d = v0Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f221479d.f221488h = true;
        return TRTCCloud.sharedInstance(a3.f181960a);
    }
}
