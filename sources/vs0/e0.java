package vs0;

import com.tencent.mm.mj_template.sns.compose.widget.d5;
import com.tencent.mm.mj_template.sns.compose.widget.j5;
import com.tencent.mm.mj_template.sns.compose.widget.l5;
import com.tencent.mm.mj_template.sns.compose.widget.l7;
import com.tencent.mm.sdk.platformtools.m2;
import j1.p4;
import j1.u2;
import java.util.List;

/* loaded from: classes6.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.mj_template.sns.compose.widget.c1 f385730d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l7 f385731e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(com.tencent.mm.mj_template.sns.compose.widget.c1 c1Var, l7 l7Var) {
        super(1);
        this.f385730d = c1Var;
        this.f385731e = l7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.mj_template.sns.compose.widget.c1 c1Var = this.f385730d;
        if (zBooleanValue != c1Var.f65792y && zBooleanValue) {
            String strA = this.f385731e.a();
            m2.j("MicroMsg.SnsTemplate.MoreTemplateBottomSheetState", "setInitialSelectId ".concat(strA), null);
            c1Var.f65778k = strA;
            if (strA.length() == 0) {
                m2.s("MicroMsg.SnsTemplate.MoreTemplateBottomSheetState", "updateInitialItemSelectedState: " + c1Var.f65778k + ", templateDataSize: " + ((List) ((p4) c1Var.f65777j).getValue()).size(), null);
            } else {
                StringBuilder sb6 = new StringBuilder("update item to select ");
                sb6.append(c1Var.f65778k);
                sb6.append(' ');
                l5 l5Var = c1Var.f65782o;
                sb6.append(l5Var != null ? l5Var.f65955a : null);
                m2.j("MicroMsg.SnsTemplate.MoreTemplateBottomSheetState", sb6.toString(), null);
                j5 j5VarA = j5.f65901m.a(c1Var.f65778k);
                d5 d5Var = j5VarA instanceof d5 ? (d5) j5VarA : null;
                if (d5Var != null) {
                    c1Var.f65779l = c1Var.f65778k;
                }
                l5 l5Var2 = c1Var.f65782o;
                if (!kotlin.jvm.internal.o.b(l5Var2 != null ? l5Var2.f65955a : null, c1Var.f65778k)) {
                    l5 l5Var3 = c1Var.f65782o;
                    com.tencent.mm.mj_template.sns.compose.widget.r rVar = l5Var3 != null ? l5Var3.f65956b : null;
                    if (rVar != null) {
                        rVar.b(false);
                    }
                    c1Var.f65782o = d5Var;
                    u2 u2Var = c1Var.f65780m;
                    if (d5Var != null) {
                        com.tencent.mm.mj_template.sns.compose.widget.r rVar2 = d5Var.f65956b;
                        if (rVar2 != null) {
                            rVar2.b(true);
                        }
                        ((p4) u2Var).setValue(Boolean.TRUE);
                    } else {
                        ((p4) u2Var).setValue(Boolean.FALSE);
                    }
                }
            }
        }
        if (!c1Var.f65791x && c1Var.f65792y != zBooleanValue) {
            c1Var.f65791x = true;
        }
        c1Var.f65792y = zBooleanValue;
        return oh5.f0.f319900a;
    }
}
