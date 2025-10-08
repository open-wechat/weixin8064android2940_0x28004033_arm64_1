package pa4;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import hu0.i1;
import hu0.j1;
import hu0.m0;

/* loaded from: classes9.dex */
public final class x implements m0 {
    @Override // hu0.m0
    public void a(j1 event) {
        kotlin.jvm.internal.o.g(event, "event");
        Integer numValueOf = Integer.valueOf(event.f264995c);
        i1 i1Var = event.f264993a;
        m2.j("MicroMsg.XUpdate.XUpdateHelper", "CdnPLCJavaHelperListener %s %s", i1Var, numValueOf);
        int iOrdinal = i1Var.ordinal();
        String str = event.f264994b;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                dm.l lVar = event.f264996d;
                String str2 = lVar != null ? lVar.field_fullpath : null;
                if (str2 == null) {
                    str2 = "";
                }
                if (TextUtils.isEmpty(str2)) {
                    c0.a(c0.f326176a, str, new v(event));
                }
                if (event.f264998f != null) {
                    c0.a(c0.f326176a, str, new w(event, str2));
                    return;
                }
                return;
            }
            if (iOrdinal == 2) {
                dm.f fVar = event.f264997e;
                if (fVar != null) {
                    kotlin.jvm.internal.d0 d0Var = new kotlin.jvm.internal.d0();
                    long j16 = fVar.field_finishedLength;
                    d0Var.f292773d = (j16 / fVar.field_toltalLength) * 100;
                    m2.j("MicroMsg.XUpdate.XUpdateHelper", "progress %s/%s percent:%s", Long.valueOf(j16), Long.valueOf(fVar.field_toltalLength), Double.valueOf(d0Var.f292773d));
                    if (d0Var.f292773d < 0.0d) {
                        d0Var.f292773d = 0.0d;
                    }
                    if (d0Var.f292773d > 100.0d) {
                        d0Var.f292773d = 100.0d;
                    }
                    c0.a(c0.f326176a, str, new u(event, d0Var));
                    return;
                }
                return;
            }
            if (iOrdinal == 6 || iOrdinal == 7) {
                c0.a(c0.f326176a, str, new t(event));
                return;
            } else if (iOrdinal != 10) {
                return;
            }
        }
        c0.a(c0.f326176a, str, new s(event));
    }
}
