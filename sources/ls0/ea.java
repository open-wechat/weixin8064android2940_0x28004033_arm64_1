package ls0;

import com.tencent.maas.camstudio.MJCamoSession;
import com.tencent.maas.camstudio.frame.VideoFrame;

/* loaded from: classes15.dex */
public final class ea extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VideoFrame f299552d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f299553e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f299554f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.camstudio.y f299555g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f299556h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f299557i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea(VideoFrame videoFrame, String str, boolean z16, com.tencent.maas.camstudio.y yVar, boolean z17, boolean z18) {
        super(2);
        this.f299552d = videoFrame;
        this.f299553e = str;
        this.f299554f = z16;
        this.f299555g = yVar;
        this.f299556h = z17;
        this.f299557i = z18;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamoSession camoSession = (MJCamoSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camoSession, "camoSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        camoSession.n(this.f299552d, this.f299553e, this.f299554f, this.f299555g, this.f299556h, this.f299557i, new xa(cb6));
        return oh5.f0.f319900a;
    }
}
