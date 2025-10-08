package r44;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import kotlinx.coroutines.e1;

/* loaded from: classes10.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f341990d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f341991e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f341992f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f341993g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f341994h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f341995i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(long j16, e1 e1Var, String str, a aVar, int i16, String str2) {
        super(1);
        this.f341990d = j16;
        this.f341991e = e1Var;
        this.f341992f = str;
        this.f341993g = aVar;
        this.f341994h = i16;
        this.f341995i = str2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Throwable th6 = (Throwable) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f341990d;
        c0 c0Var = (c0) this.f341991e.c();
        boolean z16 = c0Var.f341977a;
        long j16 = c0Var.f341978b;
        long j17 = c0Var.f341979c;
        boolean z17 = z16 && j17 >= j16;
        if (z17) {
            u.f342022b.C(this.f341992f, true);
        }
        String strB = u.f342021a.b(u.f342026f);
        r4 r4Var = u.f342022b;
        long jMax = Math.max(r4Var.getLong(strB, 0L), jCurrentTimeMillis);
        r4Var.y(strB, jMax);
        StringBuilder sb6 = new StringBuilder("checkStartTransferJob: ");
        sb6.append(this.f341993g.name());
        sb6.append(", complete ");
        sb6.append(z17);
        sb6.append(", timeCost=");
        sb6.append(jCurrentTimeMillis);
        sb6.append(", curMaxJobTimeCost=");
        sb6.append(jMax);
        sb6.append(", err=");
        sb6.append(th6 != null ? oh5.a.b(th6) : null);
        m2.j("MicroMsg.StatusAffDBTransfer", sb6.toString(), null);
        f64.o.f226133a.l(2L, Integer.valueOf(this.f341994h), Integer.valueOf(u.f342026f), this.f341995i, Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16), Long.valueOf(j17));
        return oh5.f0.f319900a;
    }
}
