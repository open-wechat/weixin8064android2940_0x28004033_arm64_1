package ki0;

import com.tencent.trtc.TRTCCloudDef;
import oh5.f0;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f289614d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f289615e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f289616f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f289617g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f289618h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f289619i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f289620m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(int i16, int i17, int i18, int i19, int i26, int i27, int i28) {
        super(2);
        this.f289614d = i16;
        this.f289615e = i17;
        this.f289616f = i18;
        this.f289617g = i19;
        this.f289618h = i26;
        this.f289619i = i27;
        this.f289620m = i28;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        TRTCCloudDef.TRTCMixUser _mixUser = (TRTCCloudDef.TRTCMixUser) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(_mixUser, "_mixUser");
        _mixUser.zOrder = iIntValue + 1;
        int i16 = this.f289614d;
        int i17 = this.f289615e;
        _mixUser.f202310x = ((i16 - i17) - this.f289616f) - this.f289617g;
        int i18 = this.f289619i;
        int i19 = this.f289620m;
        _mixUser.f202311y = this.f289618h + ((i18 + i19) * iIntValue);
        _mixUser.width = i17;
        _mixUser.height = i19;
        return f0.f319900a;
    }
}
