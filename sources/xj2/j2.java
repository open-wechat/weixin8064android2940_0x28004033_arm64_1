package xj2;

import com.tencent.mm.sdk.platformtools.e4;
import java.util.HashMap;
import wq4.zk2;
import zd2.c6;

/* loaded from: classes3.dex */
public final class j2 extends zd2.e {

    /* renamed from: f, reason: collision with root package name */
    public final String f424152f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f424153g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f424154h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f424155i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f424156m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f424152f = "LiveRecordCountDownSlick";
        this.f424153g = oh5.h.a(c2.f424113d);
        this.f424154h = new HashMap();
        this.f424156m = oh5.h.a(new h2(this, liveContext));
    }

    public final void A3() {
        zk2 zk2Var = ((c6) this.f443727d.a(c6.class)).D;
        boolean z16 = false;
        if (zk2Var != null && zk2Var.getInteger(0) == 2) {
            z16 = true;
        }
        if (!z16) {
            ah0.v.J(null, new e2(this));
        } else {
            this.f424154h.clear();
            ((e4) ((oh5.n) this.f424156m).getValue()).d();
        }
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        this.f424154h.clear();
        ((e4) ((oh5.n) this.f424156m).getValue()).d();
    }
}
