package wl4;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f393480a = new a();

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            r10 = this;
            cc0.e r0 = ol4.f.aa()
            ol4.f r0 = (ol4.f) r0
            ol4.h r0 = r0.f320551d
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.String r1 = r0.h()
            ol4.i r2 = r0.f320562i
            java.lang.String r1 = r2.a(r1)
            boolean r0 = r0.g()
            ul4.u r3 = ul4.u.h()
            boolean r4 = ul4.u.M
            r5 = 1
            if (r4 == 0) goto L28
            boolean r3 = r3.f374104a
            if (r3 == 0) goto L2b
            r3 = r5
            goto L2c
        L28:
            r3.getClass()
        L2b:
            r3 = 0
        L2c:
            int r4 = r2.f320570b
            int r6 = r2.f320571c
            if (r4 != 0) goto L33
            return
        L33:
            com.tencent.mm.autogen.mmdata.rpt.FavoriteNoteOpenReportStruct r7 = new com.tencent.mm.autogen.mmdata.rpt.FavoriteNoteOpenReportStruct
            r7.<init>()
            long r8 = (long) r4
            r7.f53509d = r8
            java.lang.String r2 = r2.f320569a
            java.lang.String r4 = "sessionID"
            java.lang.String r2 = r7.b(r4, r2, r5)
            r7.f53510e = r2
            java.lang.String r2 = "noteid"
            java.lang.String r1 = r7.b(r2, r1, r5)
            r7.f53511f = r1
            r7.f53512g = r0
            r7.f53513h = r3
            r7.f53514i = r6
            r7.k()
            wl4.a r0 = wl4.a.f393480a
            r0.b(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wl4.a.a():void");
    }

    public final void b(ql3.a aVar) {
        if (m2.g() <= 1) {
            String strN = aVar.n();
            o.f(strN, "toShowString(...)");
            m2.j("MicroMsg.WNNoteReporter", "report%s %s", Integer.valueOf(aVar.g()), i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
        }
    }
}
