package jr2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;

/* loaded from: classes12.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f283194d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(k0 k0Var) {
        super(1);
        this.f283194d = k0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ITPPlayer iTPPlayer = (ITPPlayer) obj;
        long propertyLong = iTPPlayer != null ? iTPPlayer.getPropertyLong(205) : 0L;
        int videoWidth = iTPPlayer != null ? iTPPlayer.getVideoWidth() : 0;
        int videoHeight = iTPPlayer != null ? iTPPlayer.getVideoHeight() : 0;
        k0 k0Var = this.f283194d;
        m2.j(k0Var.f283171g, "setInputContentInfo, size:[" + videoWidth + ", " + videoHeight + "], rotate:" + propertyLong, null);
        k0Var.f283174m.l(videoWidth, videoHeight, (int) propertyLong);
        di5.a aVar = k0Var.f283181t;
        if (aVar != null) {
            ((a0) aVar).invoke();
        }
        return oh5.f0.f319900a;
    }
}
