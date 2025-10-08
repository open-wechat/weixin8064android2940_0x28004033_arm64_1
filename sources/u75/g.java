package u75;

import android.util.Size;

/* loaded from: classes13.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f370954d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a85.r f370955e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, a85.r rVar) {
        super(1);
        this.f370954d = jVar;
        this.f370955e = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        y75.a aVar = (y75.a) this.f370954d.f371013o.remove(Long.valueOf(jLongValue / 1000));
        int i16 = 0;
        a85.r rVar = this.f370955e;
        if (aVar == null) {
            n85.c.f309425a.e("MicroMsg.ILinkVoIP.DecoderManager", "getFrameInfo: get info for frame idx " + jLongValue + " error", new Object[0]);
            return new oh5.l(((a85.m) rVar).f1619j, 0);
        }
        Size size = ((a85.m) rVar).f1619j;
        int i17 = aVar.f432800g;
        if (i17 == 2) {
            i16 = 90;
        } else if (i17 == 3) {
            i16 = 180;
        } else if (i17 == 4) {
            i16 = 270;
        }
        return new oh5.l(size, Integer.valueOf(i16));
    }
}
