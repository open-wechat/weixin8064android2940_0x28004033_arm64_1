package pl5;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* loaded from: classes14.dex */
public final class i {

    /* renamed from: k */
    public static final String f328478k;

    /* renamed from: l */
    public static final String f328479l;

    /* renamed from: a */
    public final String f328480a;

    /* renamed from: b */
    public final i0 f328481b;

    /* renamed from: c */
    public final String f328482c;

    /* renamed from: d */
    public final r0 f328483d;

    /* renamed from: e */
    public final int f328484e;

    /* renamed from: f */
    public final String f328485f;

    /* renamed from: g */
    public final i0 f328486g;

    /* renamed from: h */
    public final g0 f328487h;

    /* renamed from: i */
    public final long f328488i;

    /* renamed from: j */
    public final long f328489j;

    static {
        xl5.k kVar = xl5.k.f424770a;
        kVar.getClass();
        f328478k = "OkHttp-Sent-Millis";
        kVar.getClass();
        f328479l = "OkHttp-Received-Millis";
    }

    public i(bm5.h0 h0Var) throws IOException {
        try {
            bm5.m mVarB = bm5.v.b(h0Var);
            bm5.b0 b0Var = (bm5.b0) mVarB;
            this.f328480a = b0Var.V0();
            this.f328482c = b0Var.V0();
            h0 h0Var2 = new h0();
            int iB = j.b(mVarB);
            for (int i16 = 0; i16 < iB; i16++) {
                h0Var2.a(b0Var.V0());
            }
            this.f328481b = new i0(h0Var2);
            tl5.m mVarA = tl5.m.a(b0Var.V0());
            this.f328483d = mVarA.f365750a;
            this.f328484e = mVarA.f365751b;
            this.f328485f = mVarA.f365752c;
            h0 h0Var3 = new h0();
            int iB2 = j.b(mVarB);
            for (int i17 = 0; i17 < iB2; i17++) {
                h0Var3.a(b0Var.V0());
            }
            String str = f328478k;
            String strC = h0Var3.c(str);
            String str2 = f328479l;
            String strC2 = h0Var3.c(str2);
            h0Var3.d(str);
            h0Var3.d(str2);
            this.f328488i = strC != null ? Long.parseLong(strC) : 0L;
            this.f328489j = strC2 != null ? Long.parseLong(strC2) : 0L;
            this.f328486g = new i0(h0Var3);
            if (this.f328480a.startsWith("https://")) {
                String strV0 = b0Var.V0();
                if (strV0.length() > 0) {
                    throw new IOException("expected \"\" but was \"" + strV0 + "\"");
                }
                this.f328487h = new g0(!b0Var.u1() ? e1.a(b0Var.V0()) : e1.SSL_3_0, r.a(b0Var.V0()), ql5.e.l(a(mVarB)), ql5.e.l(a(mVarB)));
            } else {
                this.f328487h = null;
            }
        } finally {
            h0Var.close();
        }
    }

    public final List a(bm5.m mVar) throws IOException, CertificateException {
        int iB = j.b(mVar);
        if (iB == -1) {
            return Collections.emptyList();
        }
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            ArrayList arrayList = new ArrayList(iB);
            for (int i16 = 0; i16 < iB; i16++) {
                String strV0 = mVar.V0();
                bm5.k kVar = new bm5.k();
                kVar.A(bm5.o.i(strV0));
                arrayList.add(certificateFactory.generateCertificate(new bm5.j(kVar)));
            }
            return arrayList;
        } catch (CertificateException e16) {
            throw new IOException(e16.getMessage());
        }
    }

    public final void b(bm5.l lVar, List list) throws IOException {
        try {
            lVar.x(list.size()).e(10);
            int size = list.size();
            for (int i16 = 0; i16 < size; i16++) {
                lVar.J0(bm5.o.p(((Certificate) list.get(i16)).getEncoded()).h()).e(10);
            }
        } catch (CertificateEncodingException e16) {
            throw new IOException(e16.getMessage());
        }
    }

    public void c(rl5.h hVar) throws Throwable {
        bm5.l lVarA = bm5.v.a(hVar.d(0));
        bm5.z zVar = (bm5.z) lVarA;
        String str = this.f328480a;
        zVar.J0(str);
        zVar.e(10);
        zVar.J0(this.f328482c);
        zVar.e(10);
        i0 i0Var = this.f328481b;
        zVar.x(i0Var.f328490a.length / 2);
        zVar.e(10);
        int length = i0Var.f328490a.length / 2;
        for (int i16 = 0; i16 < length; i16++) {
            zVar.J0(i0Var.d(i16));
            zVar.J0(": ");
            zVar.J0(i0Var.f(i16));
            zVar.e(10);
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f328483d == r0.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb6.append(' ');
        sb6.append(this.f328484e);
        String str2 = this.f328485f;
        if (str2 != null) {
            sb6.append(' ');
            sb6.append(str2);
        }
        zVar.J0(sb6.toString());
        zVar.e(10);
        i0 i0Var2 = this.f328486g;
        zVar.x((i0Var2.f328490a.length / 2) + 2);
        zVar.e(10);
        int length2 = i0Var2.f328490a.length / 2;
        for (int i17 = 0; i17 < length2; i17++) {
            zVar.J0(i0Var2.d(i17));
            zVar.J0(": ");
            zVar.J0(i0Var2.f(i17));
            zVar.e(10);
        }
        zVar.J0(f328478k);
        zVar.J0(": ");
        zVar.x(this.f328488i);
        zVar.e(10);
        zVar.J0(f328479l);
        zVar.J0(": ");
        zVar.x(this.f328489j);
        zVar.e(10);
        if (str.startsWith("https://")) {
            zVar.e(10);
            g0 g0Var = this.f328487h;
            zVar.J0(g0Var.f328470b.f328602a);
            zVar.e(10);
            b(lVarA, g0Var.f328471c);
            b(lVarA, g0Var.f328472d);
            zVar.J0(g0Var.f328469a.f328461d);
            zVar.e(10);
        }
        zVar.close();
    }

    public i(a1 a1Var) {
        i0 i0Var;
        this.f328480a = a1Var.f328430d.f328656a.f328513h;
        int i16 = tl5.g.f365730a;
        i0 i0Var2 = a1Var.f328437n.f328430d.f328658c;
        i0 i0Var3 = a1Var.f328435i;
        Set setF = tl5.g.f(i0Var3);
        if (setF.isEmpty()) {
            i0Var = new i0(new h0());
        } else {
            h0 h0Var = new h0();
            int length = i0Var2.f328490a.length / 2;
            for (int i17 = 0; i17 < length; i17++) {
                String strD = i0Var2.d(i17);
                if (setF.contains(strD)) {
                    String strF = i0Var2.f(i17);
                    i0.a(strD);
                    i0.b(strF, strD);
                    h0Var.b(strD, strF);
                }
            }
            i0Var = new i0(h0Var);
        }
        this.f328481b = i0Var;
        this.f328482c = a1Var.f328430d.f328657b;
        this.f328483d = a1Var.f328431e;
        this.f328484e = a1Var.f328432f;
        this.f328485f = a1Var.f328433g;
        this.f328486g = i0Var3;
        this.f328487h = a1Var.f328434h;
        this.f328488i = a1Var.f328440q;
        this.f328489j = a1Var.f328441r;
    }
}
