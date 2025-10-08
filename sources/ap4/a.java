package ap4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import rg0.j1;
import wq4.gt4;

/* loaded from: classes7.dex */
public class a extends b implements m {

    /* renamed from: q */
    public final int f8593q;

    /* renamed from: r */
    public final int f8594r;

    /* renamed from: s */
    public final l f8595s;

    /* renamed from: t */
    public boolean f8596t;

    /* renamed from: u */
    public String f8597u;

    /* renamed from: v */
    public final List f8598v;

    /* renamed from: w */
    public final List f8599w;

    /* renamed from: x */
    public int f8600x;

    /* renamed from: y */
    public int f8601y;

    /* renamed from: z */
    public int f8602z = 0;

    public a(l lVar) {
        this.f8595s = lVar;
        int iO = 32768;
        try {
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("ParallelUploadPartSize");
            if (x8.K0(strD)) {
                m2.j("MicroMsg.CGIFileUploader", "getFileSizeLimit nullOrNil", null);
            } else {
                m2.j("MicroMsg.CGIFileUploader", "getFileSizeLimit " + strD, null);
            }
            iO = x8.O(strD, 32768);
        } catch (Throwable th6) {
            m2.n("MicroMsg.CGIFileUploader", th6, "getFileSizeLimit", new Object[0]);
        }
        this.f8594r = iO;
        this.f8593q = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_cgi_upload_concurrent_max_android, 10);
        this.f8598v = Collections.synchronizedList(new ArrayList());
        this.f8599w = Collections.synchronizedList(new ArrayList());
    }

    public void a(j jVar, boolean z16, int i16) {
        m2.e("MicroMsg.CGIFileUploader", "upload section failure, index = %s, canRetry:%s, retCode:%s", Integer.valueOf(jVar.f8663e.f8653b), Boolean.valueOf(z16), Integer.valueOf(i16));
        this.f8598v.remove(jVar);
        if (!z16) {
            c();
            l lVar = this.f8595s;
            if (lVar != null) {
                ((e) lVar).c(this, this.f8597u, i16);
                return;
            }
            return;
        }
        jVar.f8660b++;
        int i17 = jVar.f8663e.f8653b;
        List list = this.f8599w;
        if (i17 == 0) {
            list.add(0, jVar);
            e();
        } else if (i17 == this.f8600x - 1) {
            list.add(jVar);
            e();
        } else {
            list.add(0, jVar);
            d(this.f8601y);
        }
    }

    public void b() {
        if (this.f8596t) {
            return;
        }
        if (!w6.k(this.f8603a)) {
            m2.e("MicroMsg.CGIFileUploader", "file %s not exist", this.f8603a);
            l lVar = this.f8595s;
            if (lVar != null) {
                ((e) lVar).c(this, this.f8597u, -30001);
                return;
            }
            return;
        }
        long j16 = this.f8604b;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            h hVar = new h();
            hVar.f8652a = this.f8603a;
            hVar.f8653b = i16;
            hVar.f8654c = i17;
            hVar.f8656e = this.f8618p;
            int i18 = this.f8594r;
            int i19 = i17 + i18;
            long j17 = i19;
            if (j17 > j16) {
                hVar.f8655d = (int) (j16 - i17);
            } else {
                hVar.f8655d = i18;
            }
            j jVar = new j();
            jVar.f8667i = this;
            jVar.f8663e = hVar;
            jVar.f8659a = i16;
            jVar.f8660b = 0;
            jVar.f8665g = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_parallel_cgi_upload_retry_max_android, 3);
            if (i16 == 0) {
                this.f8614l = w6.q(this.f8603a);
                gt4 gt4Var = new gt4();
                gt4Var.f400269d = this.f8605c;
                gt4Var.f400270e = this.f8606d;
                gt4Var.f400271f = (int) this.f8604b;
                gt4Var.f400272g = this.f8614l;
                gt4Var.f400273h = i18;
                gt4Var.f400274i = this.f8607e;
                gt4Var.f400275m = this.f8608f;
                gt4Var.f400277o = this.f8609g;
                gt4Var.f400278p = this.f8610h;
                gt4Var.f400279q = this.f8611i;
                gt4Var.f400276n = null;
                gt4Var.f400280r = this.f8612j;
                gt4Var.f400281s = this.f8613k;
                gt4Var.f400284v = this.f8617o;
                gt4Var.f400283u = this.f8616n;
                if (this.f8615m) {
                    gt4Var.f400282t = "HDVideo:1";
                }
                jVar.f8662d = gt4Var;
            }
            List list = this.f8599w;
            list.add(jVar);
            i16++;
            if (j17 >= j16) {
                this.f8600x = list.size();
                m2.j("MicroMsg.CGIFileUploader", "will start upload, file = %s, scene = %s, fileType = %s, sectionLen = %s, sectionCount = %s", this.f8603a, Integer.valueOf(this.f8605c), Integer.valueOf(this.f8606d), Integer.valueOf(i18), Integer.valueOf(list.size()));
                this.f8596t = true;
                e();
                return;
            }
            i17 = i19;
        }
    }

    public void c() {
        this.f8596t = false;
        for (j jVar : this.f8598v) {
            jVar.f8664f = false;
            jVar.f8666h = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x007b, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean d(int r10) {
        /*
            r9 = this;
            boolean r0 = r9.f8596t
            r1 = 0
            r2 = 0
            java.lang.String r3 = "MicroMsg.CGIFileUploader"
            if (r0 != 0) goto Le
            java.lang.String r10 = "it means error has occurred, return."
            com.tencent.mm.sdk.platformtools.m2.j(r3, r10, r1)
            return r2
        Le:
            java.util.List r0 = r9.f8598v
            int r4 = r0.size()
            int r5 = r9.f8593q
            r6 = 1
            if (r4 >= r5) goto L7b
            java.util.List r4 = r9.f8599w
            int r5 = r4.size()
            if (r5 <= r6) goto L7b
            int r5 = r10 + (-1)
            int r7 = r9.f8602z
            if (r5 != r7) goto L4c
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            int r0 = r9.f8602z
            int r0 = r0 + r6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r0}
            java.lang.String r0 = "The whole piece is uploaded, but the limit value is not updated [%s, %s]"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r10)
            r9.c()
            ap4.l r10 = r9.f8595s
            if (r10 == 0) goto L4b
            java.lang.String r0 = r9.f8597u
            ap4.e r10 = (ap4.e) r10
            r1 = -30004(0xffffffffffff8acc, float:NaN)
            r10.c(r9, r0, r1)
        L4b:
            return r2
        L4c:
            java.lang.Object r5 = r4.get(r2)
            ap4.j r5 = (ap4.j) r5
            int r7 = r5.f8659a
            int r8 = r9.f8602z
            if (r7 <= r8) goto L5f
            java.lang.String r10 = "upload too fast, need to wait for the previous task to complete first"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r10, r1)
            return r6
        L5f:
            r4.remove(r2)
            r0.add(r5)
            r5.a()
            ap4.h r0 = r5.f8663e
            int r0 = r0.f8653b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r4 = "start section idx = %s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r0)
            goto Le
        L7b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ap4.a.d(int):boolean");
    }

    public final void e() {
        List list = this.f8599w;
        if (list.size() >= 1) {
            j jVar = (j) list.get(0);
            list.remove(0);
            this.f8598v.add(jVar);
            jVar.a();
            return;
        }
        m2.e("MicroMsg.CGIFileUploader", "no section to upload, file:%s", this.f8603a);
        l lVar = this.f8595s;
        if (lVar != null) {
            ((e) lVar).c(this, this.f8597u, -30003);
        }
    }
}
