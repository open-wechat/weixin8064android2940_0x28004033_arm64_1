package vs0;

import com.tencent.mm.mj_template.sns.compose.widget.z4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.mj_template.sns.compose.widget.c1 f385742d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(com.tencent.mm.mj_template.sns.compose.widget.c1 c1Var) {
        super(1);
        this.f385742d = c1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.mj_template.sns.compose.widget.c1 c1Var = this.f385742d;
        c1Var.f65791x = false;
        if (!zBooleanValue) {
            if (!c1Var.f65792y && c1Var.f65789v) {
                m2.j("MicroMsg.SnsTemplate.MoreTemplateBottomSheetState", "onInitSelectTemplateSelected: " + c1Var.f65778k, null);
                c1Var.f65789v = false;
                z4 z4Var = new z4(c1Var.f65778k);
                if (c1Var.f65770c) {
                    c1Var.a(z4Var, null);
                } else {
                    m2.j("MicroMsg.SnsTemplate.MoreTemplateBottomSheetState", "onTemplateSelected: " + z4Var.f65955a, null);
                    kotlinx.coroutines.l.d(c1Var.f65768a, null, null, new com.tencent.mm.mj_template.sns.compose.widget.b1(c1Var, z4Var, null), 3, null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
