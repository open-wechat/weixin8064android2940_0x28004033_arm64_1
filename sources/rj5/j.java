package rj5;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import kotlin.jvm.internal.o;
import nj5.l1;
import nj5.o0;
import nj5.u0;
import qj5.q;
import qj5.r;
import uj5.h0;
import uj5.l;
import uj5.z;

/* loaded from: classes14.dex */
public final class j {

    /* renamed from: a */
    public static final j f346674a = new j();

    /* renamed from: b */
    public static final l f346675b;

    static {
        l lVar = new l();
        lVar.a(r.f337687a);
        lVar.a(r.f337688b);
        lVar.a(r.f337689c);
        lVar.a(r.f337690d);
        lVar.a(r.f337691e);
        lVar.a(r.f337692f);
        lVar.a(r.f337693g);
        lVar.a(r.f337694h);
        lVar.a(r.f337695i);
        lVar.a(r.f337696j);
        lVar.a(r.f337697k);
        lVar.a(r.f337698l);
        lVar.a(r.f337699m);
        lVar.a(r.f337700n);
        f346675b = lVar;
    }

    public static final boolean d(u0 proto) {
        o.g(proto, "proto");
        pj5.c cVar = c.f346662a;
        pj5.c cVar2 = c.f346662a;
        Object objF = proto.f(r.f337691e);
        o.f(objF, "getExtension(...)");
        Boolean boolC = cVar2.c(((Number) objF).intValue());
        o.f(boolC, "get(...)");
        return boolC.booleanValue();
    }

    public static final oh5.l f(String[] data, String[] strings) throws z {
        o.g(data, "data");
        o.g(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.b(data));
        h hVarG = f346674a.g(byteArrayInputStream, strings);
        uj5.d dVar = (uj5.d) nj5.o.R;
        dVar.getClass();
        uj5.h hVar = new uj5.h(byteArrayInputStream);
        h0 h0Var = (h0) dVar.a(hVar, f346675b);
        try {
            hVar.a(0);
            dVar.b(h0Var);
            return new oh5.l(hVarG, (nj5.o) h0Var);
        } catch (z e16) {
            e16.f373541d = h0Var;
            throw e16;
        }
    }

    public static final oh5.l h(String[] data, String[] strings) throws z {
        o.g(data, "data");
        o.g(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.b(data));
        h hVarG = f346674a.g(byteArrayInputStream, strings);
        uj5.d dVar = (uj5.d) o0.f312234r;
        dVar.getClass();
        uj5.h hVar = new uj5.h(byteArrayInputStream);
        h0 h0Var = (h0) dVar.a(hVar, f346675b);
        try {
            hVar.a(0);
            dVar.b(h0Var);
            return new oh5.l(hVarG, (o0) h0Var);
        } catch (z e16) {
            e16.f373541d = h0Var;
            throw e16;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final rj5.e a(nj5.r r17, pj5.g r18, pj5.k r19) {
        /*
            r16 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            java.lang.String r3 = "proto"
            kotlin.jvm.internal.o.g(r0, r3)
            java.lang.String r3 = "nameResolver"
            kotlin.jvm.internal.o.g(r1, r3)
            java.lang.String r3 = "typeTable"
            kotlin.jvm.internal.o.g(r2, r3)
            uj5.u r3 = qj5.r.f337687a
            java.lang.String r4 = "constructorSignature"
            kotlin.jvm.internal.o.f(r3, r4)
            java.lang.Object r3 = pj5.i.a(r0, r3)
            qj5.g r3 = (qj5.g) r3
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L37
            int r6 = r3.f337628e
            r6 = r6 & r5
            if (r6 != r5) goto L2d
            r6 = r5
            goto L2e
        L2d:
            r6 = r4
        L2e:
            if (r6 == 0) goto L37
            int r6 = r3.f337629f
            java.lang.String r6 = r1.getString(r6)
            goto L39
        L37:
            java.lang.String r6 = "<init>"
        L39:
            if (r3 == 0) goto L4b
            int r7 = r3.f337628e
            r8 = 2
            r7 = r7 & r8
            if (r7 != r8) goto L42
            r4 = r5
        L42:
            if (r4 == 0) goto L4b
            int r0 = r3.f337630g
            java.lang.String r0 = r1.getString(r0)
            goto L92
        L4b:
            java.util.List r0 = r0.f312280h
            java.lang.String r3 = "getValueParameterList(...)"
            kotlin.jvm.internal.o.f(r0, r3)
            java.util.ArrayList r7 = new java.util.ArrayList
            r3 = 10
            int r3 = ph5.d0.q(r0, r3)
            r7.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L61:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L82
            java.lang.Object r3 = r0.next()
            nj5.y1 r3 = (nj5.y1) r3
            rj5.j r4 = rj5.j.f346674a
            kotlin.jvm.internal.o.d(r3)
            nj5.l1 r3 = pj5.j.e(r3, r2)
            java.lang.String r3 = r4.e(r3, r1)
            if (r3 != 0) goto L7e
            r0 = 0
            return r0
        L7e:
            r7.add(r3)
            goto L61
        L82:
            java.lang.String r8 = ""
            java.lang.String r9 = "("
            java.lang.String r10 = ")V"
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 56
            r15 = 0
            java.lang.String r0 = ph5.n0.e0(r7, r8, r9, r10, r11, r12, r13, r14, r15)
        L92:
            rj5.e r1 = new rj5.e
            r1.<init>(r6, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: rj5.j.a(nj5.r, pj5.g, pj5.k):rj5.e");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final rj5.d b(nj5.u0 r7, pj5.g r8, pj5.k r9, boolean r10) {
        /*
            r6 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.o.g(r8, r0)
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.o.g(r9, r0)
            uj5.u r0 = qj5.r.f337690d
            java.lang.String r1 = "propertySignature"
            kotlin.jvm.internal.o.f(r0, r1)
            java.lang.Object r0 = pj5.i.a(r7, r0)
            qj5.j r0 = (qj5.j) r0
            r1 = 0
            if (r0 != 0) goto L20
            return r1
        L20:
            int r2 = r0.f337642e
            r3 = 1
            r2 = r2 & r3
            r4 = 0
            if (r2 != r3) goto L29
            r2 = r3
            goto L2a
        L29:
            r2 = r4
        L2a:
            if (r2 == 0) goto L2f
            qj5.d r0 = r0.f337643f
            goto L30
        L2f:
            r0 = r1
        L30:
            if (r0 != 0) goto L35
            if (r10 == 0) goto L35
            return r1
        L35:
            if (r0 == 0) goto L44
            int r10 = r0.f337617e
            r10 = r10 & r3
            if (r10 != r3) goto L3e
            r10 = r3
            goto L3f
        L3e:
            r10 = r4
        L3f:
            if (r10 == 0) goto L44
            int r10 = r0.f337618f
            goto L46
        L44:
            int r10 = r7.f312339i
        L46:
            if (r0 == 0) goto L59
            int r2 = r0.f337617e
            r5 = 2
            r2 = r2 & r5
            if (r2 != r5) goto L4f
            goto L50
        L4f:
            r3 = r4
        L50:
            if (r3 == 0) goto L59
            int r7 = r0.f337619g
            java.lang.String r7 = r8.getString(r7)
            goto L64
        L59:
            nj5.l1 r7 = pj5.j.d(r7, r9)
            java.lang.String r7 = r6.e(r7, r8)
            if (r7 != 0) goto L64
            return r1
        L64:
            rj5.d r9 = new rj5.d
            java.lang.String r8 = r8.getString(r10)
            r9.<init>(r8, r7)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: rj5.j.b(nj5.u0, pj5.g, pj5.k, boolean):rj5.d");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final rj5.e c(nj5.j0 r18, pj5.g r19, pj5.k r20) {
        /*
            r17 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            java.lang.String r3 = "proto"
            kotlin.jvm.internal.o.g(r0, r3)
            java.lang.String r3 = "nameResolver"
            kotlin.jvm.internal.o.g(r1, r3)
            java.lang.String r3 = "typeTable"
            kotlin.jvm.internal.o.g(r2, r3)
            uj5.u r3 = qj5.r.f337688b
            java.lang.String r4 = "methodSignature"
            kotlin.jvm.internal.o.f(r3, r4)
            java.lang.Object r3 = pj5.i.a(r0, r3)
            qj5.g r3 = (qj5.g) r3
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L33
            int r6 = r3.f337628e
            r6 = r6 & r5
            if (r6 != r5) goto L2d
            r6 = r5
            goto L2e
        L2d:
            r6 = r4
        L2e:
            if (r6 == 0) goto L33
            int r6 = r3.f337629f
            goto L35
        L33:
            int r6 = r0.f312103i
        L35:
            if (r3 == 0) goto L4a
            int r7 = r3.f337628e
            r8 = 2
            r7 = r7 & r8
            if (r7 != r8) goto L3e
            r4 = r5
        L3e:
            if (r4 == 0) goto L4a
            int r0 = r3.f337630g
            java.lang.String r0 = r1.getString(r0)
            r2 = r17
            goto Lce
        L4a:
            nj5.l1 r3 = pj5.j.b(r0, r2)
            java.util.List r3 = ph5.c0.j(r3)
            java.util.List r4 = r0.f312112u
            java.lang.String r5 = "getValueParameterList(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            java.util.ArrayList r5 = new java.util.ArrayList
            r7 = 10
            int r8 = ph5.d0.q(r4, r7)
            r5.<init>(r8)
            java.util.Iterator r4 = r4.iterator()
        L68:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L7f
            java.lang.Object r8 = r4.next()
            nj5.y1 r8 = (nj5.y1) r8
            kotlin.jvm.internal.o.d(r8)
            nj5.l1 r8 = pj5.j.e(r8, r2)
            r5.add(r8)
            goto L68
        L7f:
            java.util.List r3 = ph5.n0.r0(r3, r5)
            java.util.ArrayList r8 = new java.util.ArrayList
            int r4 = ph5.d0.q(r3, r7)
            r8.<init>(r4)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.util.Iterator r3 = r3.iterator()
        L92:
            boolean r4 = r3.hasNext()
            r5 = 0
            if (r4 == 0) goto Lac
            java.lang.Object r4 = r3.next()
            nj5.l1 r4 = (nj5.l1) r4
            rj5.j r7 = rj5.j.f346674a
            java.lang.String r4 = r7.e(r4, r1)
            if (r4 != 0) goto La8
            return r5
        La8:
            r8.add(r4)
            goto L92
        Lac:
            nj5.l1 r0 = pj5.j.c(r0, r2)
            r2 = r17
            java.lang.String r0 = r2.e(r0, r1)
            if (r0 != 0) goto Lb9
            return r5
        Lb9:
            java.lang.String r9 = ""
            java.lang.String r10 = "("
            java.lang.String r11 = ")"
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 56
            r16 = 0
            java.lang.String r3 = ph5.n0.e0(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            java.lang.String r0 = r3.concat(r0)
        Lce:
            rj5.e r3 = new rj5.e
            java.lang.String r1 = r1.getString(r6)
            r3.<init>(r1, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: rj5.j.c(nj5.j0, pj5.g, pj5.k):rj5.e");
    }

    public final String e(l1 l1Var, pj5.g gVar) {
        if ((l1Var.f312156f & 16) == 16) {
            return b.b(gVar.a(l1Var.f312162o));
        }
        return null;
    }

    public final h g(InputStream inputStream, String[] strArr) {
        q qVar = (q) ((uj5.d) q.f337680n).c(inputStream, f346675b);
        o.f(qVar, "parseDelimitedFrom(...)");
        return new h(qVar, strArr);
    }
}
