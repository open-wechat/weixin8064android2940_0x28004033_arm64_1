package ki0;

import com.tencent.trtc.TRTCCloudDef;
import oh5.f0;

/* loaded from: classes3.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f289621d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f289622e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(int i16, int i17) {
        super(1);
        this.f289621d = i16;
        this.f289622e = i17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TRTCCloudDef.TRTCMixUser _mixUser = (TRTCCloudDef.TRTCMixUser) obj;
        kotlin.jvm.internal.o.g(_mixUser, "_mixUser");
        _mixUser.f202310x = 0;
        _mixUser.f202311y = 0;
        _mixUser.width = this.f289621d;
        _mixUser.height = this.f289622e;
        _mixUser.zOrder = 0;
        return f0.f319900a;
    }
}
