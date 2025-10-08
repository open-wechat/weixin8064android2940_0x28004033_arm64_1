package ct;

import a80.k;
import android.text.format.DateFormat;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import g73.d;
import hs.a0;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.internal.o;
import mh3.z;
import nt0.w1;
import rs.b;
import sn0.g0;
import v55.p;
import v55.q;
import v55.w;
import wk5.i0;
import wk5.n0;
import xn4.h;
import xn4.i;

/* loaded from: classes7.dex */
public abstract class a {
    public static final String a(String str) {
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd").parse(str);
            if (date == null) {
                return str;
            }
            CharSequence charSequence = DateFormat.format(a3.j(R.string.fcl), date.getTime());
            String str2 = charSequence instanceof String ? (String) charSequence : null;
            return str2 == null ? "" : str2;
        } catch (ParseException unused) {
            return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0046 A[PHI: r0
  0x0046: PHI (r0v7 java.lang.String) = (r0v6 java.lang.String), (r0v9 java.lang.String) binds: [B:68:0x0088, B:52:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0048 A[PHI: r3
  0x0048: PHI (r3v17 java.lang.String) = (r3v9 java.lang.String), (r3v13 java.lang.String), (r3v21 java.lang.String) binds: [B:61:0x0064, B:66:0x0078, B:50:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String b(rs.b r9, java.lang.String r10, long r11, java.lang.Long r13) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r9, r0)
            xn4.h r1 = r9.f348870e
            kotlin.jvm.internal.o.g(r1, r0)
            g73.d r0 = c(r1)
            r2 = 0
            if (r0 != 0) goto L13
            goto L8b
        L13:
            int r3 = r1.f329097d
            r4 = 2
            int r3 = r3 + r4
            int r5 = r1.getInteger(r3)
            r6 = 4
            r7 = 3
            r8 = 0
            if (r5 != r6) goto L4a
            v55.o r1 = v55.p.f378948i
            v55.w r3 = v55.w.f378990r
            v55.p r3 = r1.c(r0, r3)
            java.lang.String r3 = v55.q.e(r3, r2, r8, r7, r2)
            boolean r4 = com.tencent.mm.vfs.w6.k(r3)
            if (r4 == 0) goto L33
            goto L34
        L33:
            r3 = r2
        L34:
            if (r3 != 0) goto L48
            v55.w r3 = v55.w.f378991s
            v55.p r0 = r1.c(r0, r3)
            java.lang.String r0 = v55.q.e(r0, r2, r8, r7, r2)
            boolean r1 = com.tencent.mm.vfs.w6.k(r0)
            if (r1 == 0) goto L8b
        L46:
            r2 = r0
            goto L8b
        L48:
            r2 = r3
            goto L8b
        L4a:
            int r1 = r1.getInteger(r3)
            if (r1 != r4) goto L8b
            v55.o r1 = v55.p.f378948i
            v55.w r3 = v55.w.f378982g
            v55.p r3 = r1.c(r0, r3)
            java.lang.String r3 = v55.q.e(r3, r2, r8, r7, r2)
            boolean r4 = com.tencent.mm.vfs.w6.k(r3)
            if (r4 == 0) goto L63
            goto L64
        L63:
            r3 = r2
        L64:
            if (r3 != 0) goto L48
            v55.w r3 = v55.w.f378983h
            v55.p r3 = r1.c(r0, r3)
            java.lang.String r3 = v55.q.e(r3, r2, r8, r7, r2)
            boolean r4 = com.tencent.mm.vfs.w6.k(r3)
            if (r4 == 0) goto L77
            goto L78
        L77:
            r3 = r2
        L78:
            if (r3 != 0) goto L48
            v55.w r3 = v55.w.f378985m
            v55.p r0 = r1.c(r0, r3)
            java.lang.String r0 = v55.q.e(r0, r2, r8, r7, r2)
            boolean r1 = com.tencent.mm.vfs.w6.k(r0)
            if (r1 == 0) goto L8b
            goto L46
        L8b:
            if (r2 != 0) goto Lab
            java.lang.Class<a80.k> r0 = a80.k.class
            bv4.m r0 = bv4.n0.c(r0)
            a80.k r0 = (a80.k) r0
            xn4.h r2 = r9.f348870e
            if (r13 == 0) goto L9e
            long r3 = r13.longValue()
            goto La0
        L9e:
            r3 = 0
        La0:
            r6 = r3
            r8 = 1
            r1 = r0
            mh3.z r1 = (mh3.z) r1
            r3 = r10
            r4 = r11
            java.lang.String r2 = r1.Na(r2, r3, r4, r6, r8)
        Lab:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ct.a.b(rs.b, java.lang.String, long, java.lang.Long):java.lang.String");
    }

    public static final d c(h hVar) {
        o.g(hVar, "<this>");
        w1.s();
        i iVarS = hVar.s();
        if (iVarS == null) {
            return null;
        }
        String strK = iVarS.k();
        long jD = hVar.D();
        i8 i8VarL = (jD <= 0 || !(n0.K(strK) ^ true)) ? null : g0.U0.l(strK, jD);
        d dVarNa = i8VarL != null ? ((ww.h) ((a0) bv4.n0.c(a0.class))).Na(i8VarL) : null;
        if (dVarNa == null) {
            return null;
        }
        return dVarNa;
    }

    public static final String d(b bVar, String str, long j16, Long l16) {
        o.g(bVar, "<this>");
        String strF = f(bVar.f348870e);
        if (strF != null) {
            return strF;
        }
        return ((z) ((k) bv4.n0.c(k.class))).Na(bVar.f348870e, str, j16, l16 != null ? l16.longValue() : 0L, 1);
    }

    public static final rn4.a e(b bVar) {
        o.g(bVar, "<this>");
        rn4.a aVar = new rn4.a();
        h hVar = bVar.f348870e;
        aVar.fromXml(i0.r(i0.t(hVar.getString(hVar.f329097d + 1), "&lt;", "<", false, 4, null), "&gt;", ">", false));
        return aVar;
    }

    public static final String f(h hVar) {
        o.g(hVar, "<this>");
        d dVarC = c(hVar);
        if (dVarC == null) {
            return null;
        }
        int i16 = hVar.f329097d;
        if (hVar.getInteger(i16 + 2) == 4) {
            String strE = q.e(p.f378948i.c(dVarC, w.f378992t), null, false, 3, null);
            if (w6.k(strE)) {
                return strE;
            }
            return null;
        }
        if (hVar.getInteger(i16 + 2) != 2) {
            String strE2 = q.e(p.f378948i.c(dVarC, w.f378984i), null, false, 3, null);
            if (w6.k(strE2)) {
                return strE2;
            }
            return null;
        }
        v55.o oVar = p.f378948i;
        String strE3 = q.e(oVar.c(dVarC, w.f378985m), null, false, 3, null);
        if (!w6.k(strE3)) {
            strE3 = null;
        }
        if (strE3 != null) {
            return strE3;
        }
        String strE4 = q.e(oVar.c(dVarC, w.f378984i), null, false, 3, null);
        if (w6.k(strE4)) {
            return strE4;
        }
        return null;
    }
}
