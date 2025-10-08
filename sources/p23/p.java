package p23;

import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.view.MBSurfaceStub;

/* loaded from: classes8.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323863d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f323864e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MBSurfaceStub f323865f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f323866g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f323867h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f323868i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f323869m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r0 r0Var, int i16, MBSurfaceStub mBSurfaceStub, int i17, int i18, int i19, int i26) {
        super(0);
        this.f323863d = r0Var;
        this.f323864e = i16;
        this.f323865f = mBSurfaceStub;
        this.f323866g = i17;
        this.f323867h = i18;
        this.f323868i = i19;
        this.f323869m = i26;
    }

    @Override // di5.a
    public Object invoke() {
        j23.c0 c0Var;
        MBBuildConfig mBBuildConfig = this.f323863d.f323885f;
        if (mBBuildConfig != null && (c0Var = mBBuildConfig.f139136p) != null) {
            c0Var.J2(this.f323864e, this.f323865f, this.f323866g, this.f323867h, this.f323868i, this.f323869m);
        }
        return oh5.f0.f319900a;
    }
}
