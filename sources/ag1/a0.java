package ag1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.e3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import hg1.g0;

/* loaded from: classes14.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f2970d;

    /* renamed from: e, reason: collision with root package name */
    public final b0 f2971e;

    /* renamed from: f, reason: collision with root package name */
    public final long f2972f;

    /* renamed from: g, reason: collision with root package name */
    public final long f2973g;

    /* renamed from: h, reason: collision with root package name */
    public final String f2974h;

    /* renamed from: i, reason: collision with root package name */
    public final int f2975i;

    /* renamed from: m, reason: collision with root package name */
    public final s f2976m;

    /* renamed from: n, reason: collision with root package name */
    public final String f2977n;

    /* renamed from: o, reason: collision with root package name */
    public final String f2978o;

    public a0(String str, s sVar, String str2, int i16, long j16, long j17, String str3, String str4, b0 b0Var) {
        this.f2978o = "";
        this.f2970d = str3;
        this.f2971e = b0Var;
        this.f2972f = j16;
        this.f2973g = j17;
        this.f2974h = str4;
        this.f2975i = i16;
        this.f2976m = sVar;
        this.f2977n = str2;
        this.f2978o = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.f2976m;
        int i16 = sVar.f3062d.e().f444541c - 1;
        final int i17 = this.f2975i;
        final boolean z16 = i17 == i16;
        final e3 e3Var = new e3(!z16);
        g0 g0Var = new g0(this.f2977n, this.f2972f, this.f2973g, this.f2970d, this.f2974h, new u0() { // from class: ag1.a0$$a
            @Override // com.tencent.mm.modelbase.u0
            public final void onSceneEnd(int i18, int i19, String str, n1 n1Var) {
                e3 e3Var2 = e3Var;
                a0 a0Var = this.f2979d;
                a0Var.getClass();
                int i26 = zf1.f.f444530g;
                if (i26 == 1 || i26 == 21 || i26 == 22) {
                    s sVar2 = a0Var.f2976m;
                    int i27 = sVar2.f3062d.e().f444540b;
                    int i28 = i17 + 1;
                    if (i27 < i28) {
                        zf1.f fVar = sVar2.f3062d;
                        int i29 = fVar.e().f444541c;
                        zf1.g gVarE = fVar.e();
                        if (i28 > i29) {
                            i28 = i29;
                        }
                        gVarE.f444540b = i28;
                        zf1.g gVarE2 = fVar.e();
                        gVarE2.getClass();
                        boolean z17 = x8.f182599a;
                        sVar2.f3061c.D(gVarE2.f444539a);
                    }
                }
                String str2 = ((g0) n1Var).f261347v.f336743g;
                boolean z18 = z16;
                m2.j(a0Var.f2978o, "Send Tag finish last:%b  cv:%s [%d,%d,%s] tag[%s,%s]", Boolean.valueOf(z18), e3Var2, Integer.valueOf(i18), Integer.valueOf(i19), str, a0Var.f2970d, str2);
                if (z18 && a0Var.f2970d.equals(str2)) {
                    e3Var2.c();
                }
                b0 b0Var = a0Var.f2971e;
                if (b0Var != null) {
                    ((f0$$a) b0Var).f3013a.f3012d.addAndGet(-1);
                }
            }
        });
        g0Var.P();
        Object[] objArr = {this.f2977n, this.f2970d, Integer.valueOf(g0Var.f261362d)};
        String str = this.f2978o;
        m2.j(str, "SendTagRunnable doScene talker:%s, tagTextClientId:%s, seq:%d", objArr);
        if (z16) {
            m2.s(str, "sendTag last Session :[%d/%d] wait tag resp callback .", Integer.valueOf(i17), Integer.valueOf(sVar.f3062d.e().f444541c - 1));
        }
    }

    public String toString() {
        return this.f2978o + ".sendTag";
    }
}
