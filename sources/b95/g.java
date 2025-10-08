package b95;

import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f13577d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d95.q f13578e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, d95.q qVar) {
        super(1);
        this.f13577d = jVar;
        this.f13578e = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        c95.a aVar = (c95.a) this.f13577d.f13615o.remove(Long.valueOf(jLongValue / 1000));
        int i16 = 0;
        d95.q qVar = this.f13578e;
        if (aVar == null) {
            m2.e("MicroMsg.ILinkVoIP.DecoderManager", "getFrameInfo: get info for frame idx " + jLongValue + " error", null);
            return new oh5.l(((d95.l) qVar).f209337j, 0);
        }
        Size size = ((d95.l) qVar).f209337j;
        int i17 = aVar.f21099g;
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
