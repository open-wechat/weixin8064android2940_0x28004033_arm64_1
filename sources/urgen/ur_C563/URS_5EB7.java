package urgen.ur_C563;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.u;
import rg0.j1;
import rg0.m;
import s01.s;
import u01.a;
import u01.c;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0007\u00a8\u0006\u0006"}, d2 = {"Lurgen/ur_C563/URS_5EB7;", "", "Loh5/f0;", "UR_C8FF", "<init>", "()V", "plugin-ilink_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class URS_5EB7 {
    public static final URS_5EB7 INSTANCE = new URS_5EB7();

    private URS_5EB7() {
    }

    public static final void UR_C8FF() {
        int i16;
        if (j1.a()) {
            i16 = j1.b().h();
            m2.j("MicroMsg.AffContextUtilsJavaStatic", "accHasReady uin: " + ((Object) u.a(i16)), null);
        } else {
            i16 = m.i();
            m2.j("MicroMsg.AffContextUtilsJavaStatic", "accHasNotReady uin: " + ((Object) u.a(i16)), null);
        }
        if (i16 == 0) {
            return;
        }
        s.f351324a.a();
        int i17 = c.f368708d;
        BaseObjectDef baseObjectDefUR_FC0E = UR_3275.UR_FC0E();
        o.e(baseObjectDefUR_FC0E, "null cannot be cast to non-null type com.tencent.mm.plugin.aff_biz.ur.AffContextManager");
        UR_3275.UR_52DA(((c) ((a) baseObjectDefUR_FC0E)).getCppPointer(), i16);
    }
}
