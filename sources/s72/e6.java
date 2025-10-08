package s72;

import android.content.Context;
import com.tencent.mm.plugin.finder.live.convert.convertcontroller.LiveNotInterestedController$noInterestedClickListener$2$1$1;
import com.tencent.mm.plugin.finder.live.convert.convertcontroller.LiveNotInterestedController$noInterestedExposedListener$2$1$1;
import wq4.bs0;

/* loaded from: classes2.dex */
public final class e6 extends u42.c {

    /* renamed from: e, reason: collision with root package name */
    public final String f352912e;

    /* renamed from: f, reason: collision with root package name */
    public bs0 f352913f;

    /* renamed from: g, reason: collision with root package name */
    public u72.m f352914g;

    /* renamed from: h, reason: collision with root package name */
    public final long f352915h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f352916i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f352917m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f352918n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f352919o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f352920p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f352921q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f352912e = "LiveNotInterestedController";
        this.f352915h = 3000L;
        this.f352916i = oh5.h.a(h5.f352995d);
        this.f352918n = oh5.h.a(new k5(this));
        this.f352919o = oh5.h.a(new i5(this));
        this.f352920p = oh5.h.a(new q5(store, this));
        this.f352921q = oh5.h.a(new n5(store, this));
    }

    public static final String M3(e6 e6Var) {
        return (String) ((oh5.n) e6Var.f352919o).getValue();
    }

    public static final String N3(e6 e6Var) {
        return (String) ((oh5.n) e6Var.f352918n).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object O3(s72.e6 r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.e6.O3(s72.e6, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object P3(s72.e6 r18, java.util.LinkedList r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.e6.P3(s72.e6, java.util.LinkedList, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // u42.c
    public void D3() {
        LiveNotInterestedController$noInterestedExposedListener$2$1$1 liveNotInterestedController$noInterestedExposedListener$2$1$1 = (LiveNotInterestedController$noInterestedExposedListener$2$1$1) ((oh5.n) this.f352920p).getValue();
        if (liveNotInterestedController$noInterestedExposedListener$2$1$1 != null) {
            liveNotInterestedController$noInterestedExposedListener$2$1$1.alive();
        }
        LiveNotInterestedController$noInterestedClickListener$2$1$1 liveNotInterestedController$noInterestedClickListener$2$1$1 = (LiveNotInterestedController$noInterestedClickListener$2$1$1) ((oh5.n) this.f352921q).getValue();
        if (liveNotInterestedController$noInterestedClickListener$2$1$1 != null) {
            liveNotInterestedController$noInterestedClickListener$2$1$1.alive();
        }
        this.f352913f = null;
    }

    @Override // u42.c
    public void I3() {
        c75.s0 s0Var;
        Context context;
        LiveNotInterestedController$noInterestedExposedListener$2$1$1 liveNotInterestedController$noInterestedExposedListener$2$1$1 = (LiveNotInterestedController$noInterestedExposedListener$2$1$1) ((oh5.n) this.f352920p).getValue();
        if (liveNotInterestedController$noInterestedExposedListener$2$1$1 != null) {
            liveNotInterestedController$noInterestedExposedListener$2$1$1.dead();
        }
        LiveNotInterestedController$noInterestedClickListener$2$1$1 liveNotInterestedController$noInterestedClickListener$2$1$1 = (LiveNotInterestedController$noInterestedClickListener$2$1$1) ((oh5.n) this.f352921q).getValue();
        if (liveNotInterestedController$noInterestedClickListener$2$1$1 != null) {
            liveNotInterestedController$noInterestedClickListener$2$1$1.dead();
        }
        if (this.f352917m && (s0Var = this.f369882d.f369890i) != null && (context = s0Var.f20431e) != null) {
            Q3(context, "onUnFocusFeedCenter", false, null);
        }
        this.f352913f = null;
        this.f352917m = false;
    }

    public final void Q3(Context context, String str, boolean z16, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f352912e, "[notifyRemoveFeed] scene:" + str, null);
        ah0.v.V(new t5(str2, context, this, z16));
    }
}
