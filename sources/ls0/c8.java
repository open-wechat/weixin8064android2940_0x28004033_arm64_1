package ls0;

import com.tencent.maas.camstudio.MJCamSession;
import com.tencent.maas.camstudio.frame.VideoFrame;

/* loaded from: classes15.dex */
public final class c8 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VideoFrame f299501d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f299502e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f299503f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.camstudio.y f299504g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f299505h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f299506i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8(VideoFrame videoFrame, String str, boolean z16, com.tencent.maas.camstudio.y yVar, boolean z17, boolean z18) {
        super(2);
        this.f299501d = videoFrame;
        this.f299502e = str;
        this.f299503f = z16;
        this.f299504g = yVar;
        this.f299505h = z17;
        this.f299506i = z18;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamSession camSession = (MJCamSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camSession, "camSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        camSession.l(this.f299501d, this.f299502e, this.f299503f, this.f299504g, this.f299505h, this.f299506i, new v8(cb6));
        return oh5.f0.f319900a;
    }
}
