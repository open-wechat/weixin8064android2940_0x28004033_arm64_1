package xs0;

import com.tencent.mm.mj_template.sns.compose.widget.j5;

/* loaded from: classes6.dex */
public final class w1 implements ls0.e {
    public void a(String templateId, float f16) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        j5 j5VarA = j5.f65901m.a(templateId);
        j1.u2 u2Var = j5VarA != null ? j5VarA.f65909j : null;
        if (u2Var == null) {
            return;
        }
        u2Var.setValue(Float.valueOf(f16));
    }

    public void b(String templateId) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        j5 j5VarA = j5.f65901m.a(templateId);
        if (j5VarA != null) {
            j5VarA.f65909j.setValue(Float.valueOf(-1.0f));
        }
    }
}
