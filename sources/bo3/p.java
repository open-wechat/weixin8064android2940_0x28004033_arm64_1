package bo3;

import android.content.Context;
import bv4.w;
import com.tencent.mm.plugin.scanner.model.h1;
import on3.s;

@cv4.b
/* loaded from: classes10.dex */
public final class p extends w implements xm3.j {

    /* renamed from: d */
    public final oh5.g f17248d = oh5.h.a(l.f17244d);

    public ym3.c aa(Context context, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        return new qn3.l(context, i16);
    }

    public final s da() {
        return (s) ((oh5.n) this.f17248d).getValue();
    }

    public int fa() {
        return ((Number) ((oh5.n) h1.f149580v).getValue()).intValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x01a9, code lost:
    
        if (com.tencent.mm.vfs.w6.k(r2) != false) goto L100;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String ga(long r17, java.lang.String r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bo3.p.ga(long, java.lang.String, boolean):java.lang.String");
    }

    public long ma(xm3.o oVar, xm3.q qVar) {
        if (oVar == null) {
            return 0L;
        }
        oVar.f425341b = 1;
        if (oVar.f425340a == 0) {
            oVar.f425340a = System.currentTimeMillis();
        }
        da().e(oVar.f425340a, oVar, new o(qVar));
        return oVar.f425340a;
    }
}
