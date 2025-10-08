package e14;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import i14.g0;
import i14.n;
import z00.p;

/* loaded from: classes10.dex */
public class j implements ld5.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f217719a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f217720b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pd5.e f217721c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f217722d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f217723e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f217724f;

    public j(m mVar, p pVar, int i16, pd5.e eVar, boolean z16, int i17) {
        this.f217724f = mVar;
        this.f217719a = pVar;
        this.f217720b = i16;
        this.f217721c = eVar;
        this.f217722d = z16;
        this.f217723e = i17;
    }

    @Override // ld5.b
    public void a(ld5.e eVar) {
        ld5.c cVar = (ld5.c) eVar;
        String str = cVar.f237617b;
        int i16 = cVar.f237616a;
        if (i16 == 1003) {
            str = g0.f266253b;
        } else if (i16 == 1004) {
            str = g0.f266254c;
        }
        m2.j("MicroMsg.SoterManager", "prepare callback result: %s, %s", Integer.valueOf(i16), cVar.f237617b);
        boolean zA = cVar.a();
        p pVar = this.f217719a;
        int i17 = this.f217720b;
        if (zA) {
            g0.g(0);
            if (pVar != null) {
                pVar.c(cVar);
            }
        } else {
            if (i17 >= 2) {
                if (pVar != null) {
                    pVar.b(cVar);
                }
                tm4.i.f365905a.a("5", "2", String.valueOf(cVar.f237616a), str);
            } else {
                if (i17 == 1) {
                    m2.s("MicroMsg.SoterManager", "need remove ask", null);
                    dd5.a.r();
                }
                if (pVar != null) {
                    pVar.a(i17);
                }
                m2.j("MicroMsg.SoterManager", "do prepare authkey retry: %s", Integer.valueOf(i17));
                Object obj = this.f217721c;
                if (obj instanceof n1) {
                    ((n1) obj).reset();
                }
                this.f217724f.b(this.f217719a, this.f217722d, this.f217723e, this.f217721c, i17 + 1);
            }
            n.c(2, cVar.f237616a, 1L);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17806, Integer.valueOf(cVar.f237616a), str, Integer.valueOf(i17));
    }
}
