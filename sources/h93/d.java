package h93;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class d implements c93.e {

    /* renamed from: a */
    public final /* synthetic */ e f260160a;

    public d(e eVar) {
        this.f260160a = eVar;
    }

    @Override // c93.e
    public void onOrientationChange(int i16) {
        Integer numValueOf = Integer.valueOf(i16);
        e eVar = this.f260160a;
        m2.j("MicroMsg.FloatBallContainer", "whenOrientationChange new:%d, last:%d", numValueOf, Integer.valueOf(eVar.f260163c));
        if (eVar.f260163c == i16) {
            return;
        }
        eVar.f260163c = i16;
    }
}
