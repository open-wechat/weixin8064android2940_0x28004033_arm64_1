package vs0;

import com.tencent.maas.model.MJTemplateInfo;
import com.tencent.mm.mj_template.sns.compose.widget.j5;
import com.tencent.mm.mj_template.sns.compose.widget.l5;
import com.tencent.mm.mj_template.sns.compose.widget.l7;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l7 f385857d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(l7 l7Var) {
        super(1);
        this.f385857d = l7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object next;
        MJTemplateInfo it = (MJTemplateInfo) obj;
        kotlin.jvm.internal.o.g(it, "it");
        j5 j5VarB = j5.f65901m.b(it, j5.f65902n);
        l7 l7Var = this.f385857d;
        l7Var.getClass();
        StringBuilder sb6 = new StringBuilder("addMoreTemplate: ");
        String templateId = j5VarB.f65955a;
        sb6.append(templateId);
        sb6.append(", true");
        m2.j("MicroMsg.SnsTemplate.SnsTemplateListState", sb6.toString(), null);
        Iterator it5 = l7Var.b().iterator();
        while (true) {
            if (!it5.hasNext()) {
                next = null;
                break;
            }
            next = it5.next();
            if (kotlin.jvm.internal.o.b(((l5) next).f65955a, templateId)) {
                break;
            }
        }
        l5 l5Var = (l5) next;
        if (l7Var.b().contains(j5VarB) || l5Var != null) {
            m2.j("MicroMsg.SnsTemplate.SnsTemplateListState", "added tamplateInfo has existed in template list", null);
        } else {
            l7Var.f65975o.add(j5VarB);
            l7Var.g(null);
            l7Var.f65981u = true;
            ms0.j jVar = ms0.j.f306493a;
            kotlin.jvm.internal.o.g(templateId, "templateId");
            m2.j("MicroMsg.Maas.MaasReport25621", "addRecommendFromMoreTemplate: ".concat(templateId), null);
            ((ArrayList) ms0.j.f306500h).add(templateId);
            ArrayList arrayList = (ArrayList) ms0.j.f306496d;
            if (!arrayList.contains(templateId)) {
                arrayList.add(templateId);
            }
        }
        if (l7Var.f65967g) {
            l7Var.f(templateId);
        } else {
            l7Var.e(templateId);
        }
        return oh5.f0.f319900a;
    }
}
