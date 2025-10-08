package fl0;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f231107d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f231108e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(j jVar, long j16) {
        super(1);
        this.f231107d = jVar;
        this.f231108e = j16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    @Override // di5.l
    public Object invoke(Object obj) {
        Map it = (Map) obj;
        kotlin.jvm.internal.o.g(it, "it");
        u1 u1Var = u1.f231191a;
        it.put("enable", Integer.valueOf((int) (!u1Var.e() ? 0 : u1Var.g().f231188a)));
        j jVar = this.f231107d;
        it.put("uid-collect-min", Long.valueOf(jVar.f231218d.f436542a.longValue() / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL));
        long jLongValue = 0;
        it.put("uid-collect-ratio", Long.valueOf(this.f231108e > 0 ? fi5.d.c((jVar.f231218d.f436542a.floatValue() * 100.0f) / r3) : -1L));
        String str = com.tencent.mm.sdk.platformtools.a3.f181961b;
        List listB = jVar.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listB) {
            String str2 = ((r) obj2).f231156d;
            kotlin.jvm.internal.o.d(str);
            if (!wk5.i0.x(str2, str, false, 2, null)) {
                arrayList.add(obj2);
            }
        }
        List listD0 = ph5.n0.D0(arrayList, new k2());
        if (!listD0.isEmpty()) {
            Iterator it5 = listD0.iterator();
            while (it5.hasNext()) {
                Number number = ((r) it5.next()).f231158f.f436542a;
                kotlin.jvm.internal.o.f(number, "get(...)");
                jLongValue += ((Long) number).longValue();
            }
            it.put("sum", Long.valueOf(jLongValue));
        }
        return oh5.f0.f319900a;
    }
}
