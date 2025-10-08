package y60;

import com.tencent.mm.ipcinvoker.extension.l;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.pluginsdk.model.d2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.storage.d3;
import kotlin.jvm.internal.o;
import nt0.w1;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: a */
    public static final j f430161a = new j();

    public final int a(d2 d2Var) {
        String strS;
        String str = d2Var != null ? d2Var.f178982e : null;
        long j16 = d2Var != null ? d2Var.f178981d : 0L;
        if (x8.K0(str)) {
            return 0;
        }
        if (j16 == 0) {
            if (!(d2Var != null && d2Var.f178984g == 7)) {
                return 0;
            }
        }
        if (d3.E4(str)) {
            return 2;
        }
        if (a3.q()) {
            strS = w1.s();
        } else {
            IPCString iPCString = (IPCString) l.b(z9.f182649a, IPCVoid.f64407d, i.class);
            String str2 = iPCString != null ? iPCString.f64406d : null;
            strS = str2 == null ? "" : str2;
        }
        if (o.b(str, strS)) {
            return 4;
        }
        return o.b(str, "filehelper") ? 3 : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00cc  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.HashMap b(com.tencent.mm.pluginsdk.model.d2 r14) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y60.j.b(com.tencent.mm.pluginsdk.model.d2):java.util.HashMap");
    }
}
