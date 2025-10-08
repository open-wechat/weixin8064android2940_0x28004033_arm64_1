package bf;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class z0 implements tn5.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f15015d;

    public z0(c1 c1Var) {
        this.f15015d = c1Var;
    }

    @Override // tn5.b
    public void call(Object obj) {
        m2.e("MicroMsg.MediaCastDeviceManager", "searchReleaseTimer, search time out", null);
        this.f15015d.f14871g.d();
    }
}
