package l93;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class b implements c93.e {

    /* renamed from: a */
    public final /* synthetic */ d f296843a;

    public b(d dVar) {
        this.f296843a = dVar;
    }

    @Override // c93.e
    public void onOrientationChange(int i16) {
        Integer numValueOf = Integer.valueOf(i16);
        d dVar = this.f296843a;
        m2.j("MicroMsg.MultiTaskNewFloatBallContainer", "whenOrientationChange new:%d, last:%d", numValueOf, Integer.valueOf(dVar.f296847b));
        if (dVar.f296847b == i16) {
            return;
        }
        dVar.f296847b = i16;
    }
}
