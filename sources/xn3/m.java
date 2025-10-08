package xn3;

import com.tencent.mm.plugin.scanner.model.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import ph5.h0;
import rd5.t0;
import rg0.j1;

/* loaded from: classes13.dex */
public final class m implements ao3.a {

    /* renamed from: a, reason: collision with root package name */
    public final ao3.a f425559a;

    /* renamed from: b, reason: collision with root package name */
    public final int f425560b;

    /* renamed from: c, reason: collision with root package name */
    public final int f425561c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f425562d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f425563e;

    /* renamed from: f, reason: collision with root package name */
    public long f425564f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f425565g;

    static {
        new b(null);
    }

    public m(ao3.a getProductCallback) {
        kotlin.jvm.internal.o.g(getProductCallback, "getProductCallback");
        this.f425559a = getProductCallback;
        this.f425560b = 2;
        this.f425561c = 1000;
        this.f425562d = new ArrayList();
        this.f425563e = new ArrayList();
        this.f425564f = -1L;
        r4 r4Var = h1.f149567i;
        int i16 = r4Var != null ? r4Var.getInt("scan_config_request_time_interval", 1000) : 1000;
        this.f425561c = i16;
        m2.j("MicroMsg.AiScanImageGetProductManager", "runTaskMinDurationInMs " + i16, null);
    }

    public static final void l(m mVar) {
        if (mVar.f425563e.size() >= mVar.f425560b) {
            m2.s("MicroMsg.AiScanImageGetProductManager", "doNextTask running queue full and skip", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = mVar.f425564f;
        if (j16 < 0 || jCurrentTimeMillis - j16 >= mVar.f425561c) {
            m(mVar);
            return;
        }
        if (true ^ mVar.f425562d.isEmpty()) {
            long j17 = (mVar.f425564f + mVar.f425561c) - jCurrentTimeMillis;
            mVar.f425562d.size();
            d dVar = new d(mVar);
            if (j17 > 0) {
                ((t0) t0.f344539d).k(dVar, j17, "AiScanImageGetProductManager");
            } else {
                ((t0) t0.f344539d).h(dVar, "AiScanImageGetProductManager");
            }
        }
    }

    public static final void m(m mVar) {
        ao3.f fVar = (ao3.f) h0.D(mVar.f425562d);
        if (fVar != null) {
            Integer numValueOf = Integer.valueOf(fVar.hashCode());
            p pVar = fVar.f8275d;
            m2.j("MicroMsg.AiScanImageGetProductManager", "doRunNextTask task: %s, trackId: %s, session: %s", numValueOf, Integer.valueOf(pVar.f425571f.f425509a.getId()), Long.valueOf(pVar.f425484b));
            mVar.f425563e.add(fVar);
            mVar.f425564f = System.currentTimeMillis();
            m2.j("MicroMsg.AiScanImageGetProductTask", "run getProductTask", null);
            ao3.p pVar2 = new ao3.p(pVar.f425484b, pVar, fVar.f8279h);
            ao3.m mVar2 = pVar2.f8307g;
            mVar2.h(pVar2);
            pVar2.f8309d = false;
            j1.d().a(5105, pVar2);
            long j16 = pVar2.f8305e;
            p pVar3 = pVar2.f8306f;
            int i16 = pVar3.f425485c;
            Long lValueOf = Long.valueOf(j16);
            Integer numValueOf2 = Integer.valueOf(i16);
            Integer numValueOf3 = Integer.valueOf(pVar3.f425572g);
            byte[] bArr = pVar3.f425573h;
            m2.j("MicroMsg.AiScanImageUploadTask", "doUploadImage session: %d, source: %d, scanImageType: %s, imageData: %s, %s", lValueOf, numValueOf2, numValueOf3, Integer.valueOf(bArr.length), bArr);
            c0 c0Var = pVar3.f425571f;
            if (i16 == 3 || i16 == 4) {
                int i17 = pVar3.f425486d;
                int i18 = pVar3.f425575j;
                int i19 = pVar3.f425576k;
                m2.j("MicroMsg.AiScanImageUploadTask", "uploadImage imageData: %d, imageEncodeType: %s", Integer.valueOf(bArr.length), Integer.valueOf(pVar3.f425574i));
                com.tencent.mm.plugin.scanner.model.c0 c0Var2 = new com.tencent.mm.plugin.scanner.model.c0(bArr, i18, i19, i17, pVar3.f425572g, j16, c0Var.f425509a, null, null, null);
                pVar3.f425487e = c0Var2;
                j1.d().g(c0Var2);
                mVar2.f(pVar3);
            } else {
                pVar2.b(i16, 3, -1, "source invalid: " + i16, ph5.c0.d(Integer.valueOf(c0Var.f425509a.getId())));
            }
            fVar.f8278g = pVar2;
        }
    }

    @Override // ao3.m
    public void a(a0 result) {
        kotlin.jvm.internal.o.g(result, "result");
        ((t0) t0.f344539d).B(new k(this, result));
    }

    @Override // ao3.m
    public void b(a0 result, int i16, long j16, int i17, int i18, String str) {
        kotlin.jvm.internal.o.g(result, "result");
        ((t0) t0.f344539d).B(new j(this, result, i16, j16, i17, i18, str));
    }

    @Override // ao3.k
    public void c(ao3.l task) {
        kotlin.jvm.internal.o.g(task, "task");
        if (this.f425565g) {
            m2.j("MicroMsg.AiScanImageGetProductManager", "onTaskAdd isCancelled and ignore", null);
        } else {
            this.f425559a.c(task);
        }
    }

    @Override // ao3.g
    public void d(a0 result) {
        kotlin.jvm.internal.o.g(result, "result");
        ((t0) t0.f344539d).B(new g(this, result));
    }

    @Override // ao3.g
    public void e(n request) {
        kotlin.jvm.internal.o.g(request, "request");
        if (this.f425565g) {
            m2.j("MicroMsg.AiScanImageGetProductManager", "onRetrievalStart isCancelled and ignore", null);
        } else {
            this.f425559a.e(request);
        }
    }

    @Override // ao3.m
    public void f(p request) {
        kotlin.jvm.internal.o.g(request, "request");
        if (this.f425565g) {
            m2.j("MicroMsg.AiScanImageGetProductManager", "onUploadStart isCancelled and ignore", null);
        } else {
            this.f425559a.f(request);
        }
    }

    @Override // ao3.k
    public void g(ao3.l task) {
        kotlin.jvm.internal.o.g(task, "task");
        ((t0) t0.f344539d).B(new h(this, task));
        ((t0) t0.f344539d).h(new i(this, task), "AiScanImageGetProductManager");
    }

    @Override // ao3.k
    public void h(ao3.l task) {
        kotlin.jvm.internal.o.g(task, "task");
        if (this.f425565g) {
            m2.j("MicroMsg.AiScanImageGetProductManager", "onTaskStart isCancelled and ignore", null);
        } else {
            this.f425559a.h(task);
        }
    }

    @Override // ao3.a
    public void i(d0 d0Var, di5.l addResultCallback) {
        kotlin.jvm.internal.o.g(addResultCallback, "addResultCallback");
        ((t0) t0.f344539d).B(new e(this, d0Var, addResultCallback));
    }

    @Override // ao3.k
    public void j(ao3.l task) {
        kotlin.jvm.internal.o.g(task, "task");
        this.f425559a.j(task);
    }

    @Override // ao3.g
    public void k(a0 result, int i16, long j16, int i17, String str) {
        kotlin.jvm.internal.o.g(result, "result");
        ((t0) t0.f344539d).B(new f(this, result, i16, j16, i17, str));
    }
}
