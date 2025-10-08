package ls0;

import com.tencent.maas.camstudio.frame.VideoFrame;

/* loaded from: classes15.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f299927d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VideoFrame f299928e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f299929f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f299930g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.camstudio.y f299931h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f299932i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f299933m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(f2 f2Var, VideoFrame videoFrame, String str, boolean z16, com.tencent.maas.camstudio.y yVar, boolean z17, boolean z18) {
        super(1);
        this.f299927d = f2Var;
        this.f299928e = videoFrame;
        this.f299929f = str;
        this.f299930g = z16;
        this.f299931h = yVar;
        this.f299932i = z17;
        this.f299933m = z18;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l it = (di5.l) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f299927d.f299566d.l(this.f299928e, this.f299929f, this.f299930g, this.f299931h, this.f299932i, this.f299933m, new i1(it));
        return oh5.f0.f319900a;
    }
}
