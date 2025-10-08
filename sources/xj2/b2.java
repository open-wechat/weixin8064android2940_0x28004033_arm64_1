package xj2;

import com.tencent.mm.plugin.finder.replay.FinderLiveThumbPlayerProxy;
import xm2.ha;
import xm2.pa;

/* loaded from: classes14.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveThumbPlayerProxy f424104d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ha f424105e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f424106f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f424107g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy, ha haVar, long j16, long j17) {
        super(0);
        this.f424104d = finderLiveThumbPlayerProxy;
        this.f424105e = haVar;
        this.f424106f = j16;
        this.f424107g = j17;
    }

    @Override // di5.a
    public Object invoke() {
        pa lifecycle = this.f424104d.getLifecycle();
        if (lifecycle != null) {
            pa.e(lifecycle, this.f424105e.f424938d, ((int) this.f424106f) / 1000, ((int) this.f424107g) / 1000, null, 8, null);
        }
        return oh5.f0.f319900a;
    }
}
