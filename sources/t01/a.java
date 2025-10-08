package t01;

import com.tencent.mm.app.q2;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.jvm.internal.o;
import s01.s;
import urgen.ur_C563.UR_3275;

/* loaded from: classes14.dex */
public final class a extends q2 {
    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
        s.f351324a.a();
        int i16 = u01.c.f368708d;
        BaseObjectDef baseObjectDefUR_FC0E = UR_3275.UR_FC0E();
        o.e(baseObjectDefUR_FC0E, "null cannot be cast to non-null type com.tencent.mm.plugin.aff_biz.ur.AffContextManager");
        UR_3275.UR_59BF(((u01.c) ((u01.a) baseObjectDefUR_FC0E)).getCppPointer());
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        s.f351324a.a();
        int i16 = u01.c.f368708d;
        BaseObjectDef baseObjectDefUR_FC0E = UR_3275.UR_FC0E();
        o.e(baseObjectDefUR_FC0E, "null cannot be cast to non-null type com.tencent.mm.plugin.aff_biz.ur.AffContextManager");
        UR_3275.UR_044C(((u01.c) ((u01.a) baseObjectDefUR_FC0E)).getCppPointer());
    }
}
