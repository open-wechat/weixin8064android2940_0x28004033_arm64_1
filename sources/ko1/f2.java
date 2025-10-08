package ko1;

import com.tencent.mm.autogen.events.AggressiveCleanCacheEvent;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheUI;
import java.util.List;

/* loaded from: classes8.dex */
public final class f2 implements io1.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f291990a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ byte[] f291991b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f291992c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f291993d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f291994e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f291995f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f0 f291996g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f291997h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ CleanCacheUI f291998i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f291999j;

    public f2(List list, byte[] bArr, long j16, long j17, int i16, com.tencent.mm.ui.widget.dialog.r3 r3Var, f0 f0Var, kotlin.jvm.internal.h0 h0Var, CleanCacheUI cleanCacheUI, boolean z16) {
        this.f291990a = list;
        this.f291991b = bArr;
        this.f291992c = j16;
        this.f291993d = j17;
        this.f291994e = i16;
        this.f291995f = r3Var;
        this.f291996g = f0Var;
        this.f291997h = h0Var;
        this.f291998i = cleanCacheUI;
        this.f291999j = z16;
    }

    @Override // io1.w
    public void a(int i16, long j16) {
    }

    @Override // io1.w
    public void b(boolean z16, long j16, int i16) {
        if (z16) {
            return;
        }
        if (!this.f291990a.isEmpty()) {
            ((com.tencent.mm.plugin.appbrand.service.h4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.h4.class)).w9(this.f291990a);
        }
        if (this.f291991b[6] != 127) {
            yr.k3 k3Var = (yr.k3) bv4.n0.c(yr.k3.class);
            k3Var.getClass();
            ((com.tencent.mm.plugin.appbrand.j0) k3Var).aa("ACTION_CLEAN_APPBRAND_COMMON_SPACE", false);
            yr.k3 k3Var2 = (yr.k3) bv4.n0.c(yr.k3.class);
            k3Var2.getClass();
            ((com.tencent.mm.plugin.appbrand.j0) k3Var2).aa("ACTION_CLEAN_ALL_APPBRAND_SPACE", false);
        }
        AggressiveCleanCacheEvent aggressiveCleanCacheEvent = new AggressiveCleanCacheEvent();
        aggressiveCleanCacheEvent.f51318g.f213454a = this.f291994e;
        aggressiveCleanCacheEvent.e();
        ((rd5.t0) rd5.t0.f344539d).B(new e2(this.f291995f, this.f291996g, this.f291991b, this.f291997h, this.f291998i, this.f291993d, this.f291999j));
        vl1.x.q(4, System.currentTimeMillis() - this.f291992c, Long.valueOf(this.f291993d));
    }
}
