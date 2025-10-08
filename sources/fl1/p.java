package fl1;

import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p2;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.y2;
import com.tencent.mm.sdk.platformtools.y3;
import lh4.y;

/* loaded from: classes6.dex */
public final class p {

    /* renamed from: a */
    public static final p f231301a = new p();

    /* renamed from: b */
    public static final y3 f231302b = new y3(y2.a(), 43200);

    /* JADX WARN: Removed duplicated region for block: B:111:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x004c A[PHI: r13
  0x004c: PHI (r13v1 'prefetchId' java.lang.String) = (r13v0 'prefetchId' java.lang.String), (r13v7 'prefetchId' java.lang.String) binds: [B:77:0x0017, B:89:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final wq4.kx6 a(java.lang.String r12, java.lang.String r13) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fl1.p.a(java.lang.String, java.lang.String):wq4.kx6");
    }

    public final boolean b(String str, String str2) {
        lh4.k kVar = y.I;
        lh4.b bVar = y.N;
        p2 p2Var = p2.f89035a;
        o oVar = new o(str, str2, bVar, p2.f89037c, null, null, null, null, false, null, null, 2032, null);
        boolean z16 = oVar.w() && !oVar.x();
        boolean zY = oVar.y();
        if (z16 && !zY) {
            return true;
        }
        if (zY) {
            if (oVar.m().length() > 0) {
                return b(oVar.m(), com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.i(oVar.m(), false));
            }
        }
        return false;
    }
}
