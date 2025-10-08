package xs0;

import com.tencent.mm.mj_template.sns.compose.widget.b7;
import com.tencent.mm.mj_template.sns.compose.widget.j5;
import java.util.ArrayList;
import java.util.List;
import js0.m7;
import js0.r4;

/* loaded from: classes6.dex */
public final class h2 implements b7 {

    /* renamed from: a, reason: collision with root package name */
    public final List f427379a = new ArrayList();

    @Override // com.tencent.mm.mj_template.sns.compose.widget.b7
    public void a(int i16, String templateId) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        zj0.k0 k0Var = (zj0.k0) bv4.n0.c(zj0.k0.class);
        j5 j5VarA = j5.f65901m.a(templateId);
        ((js0.o0) k0Var).fa(templateId, i16, j5VarA != null ? j5VarA.f65908i : null);
    }

    @Override // com.tencent.mm.mj_template.sns.compose.widget.b7
    public void b(kk3.o0 launchType) {
        kotlin.jvm.internal.o.g(launchType, "launchType");
    }

    @Override // com.tencent.mm.mj_template.sns.compose.widget.a7
    public void c(String templateId, int i16) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        if (kotlin.jvm.internal.o.b(templateId, "@@miaojian@@") || kotlin.jvm.internal.o.b(templateId, "@@@miaojian@@@")) {
            return;
        }
        List list = this.f427379a;
        if (((ArrayList) list).contains(templateId)) {
            return;
        }
        ((ArrayList) list).add(templateId);
        zj0.k0 k0Var = (zj0.k0) bv4.n0.c(zj0.k0.class);
        j5 j5VarA = j5.f65901m.a(templateId);
        ((js0.o0) k0Var).da(templateId, i16, j5VarA != null ? j5VarA.f65908i : null);
    }

    @Override // com.tencent.mm.mj_template.sns.compose.widget.a7
    public void d(String templateId) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        ((js0.o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).getClass();
        m7 m7Var = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new r4(m7Var, null), 3, null);
    }

    @Override // com.tencent.mm.mj_template.sns.compose.widget.b7
    public void e(int i16, String templateId) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        if (kotlin.jvm.internal.o.b(templateId, "@@miaojian@@") || kotlin.jvm.internal.o.b(templateId, "@@@miaojian@@@")) {
            return;
        }
        List list = this.f427379a;
        if (((ArrayList) list).contains(templateId)) {
            return;
        }
        ((ArrayList) list).add(templateId);
        zj0.k0 k0Var = (zj0.k0) bv4.n0.c(zj0.k0.class);
        j5 j5VarA = j5.f65901m.a(templateId);
        ((js0.o0) k0Var).da(templateId, i16, j5VarA != null ? j5VarA.f65908i : null);
    }

    @Override // com.tencent.mm.mj_template.sns.compose.widget.a7
    public void f(String templateId, int i16) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        zj0.k0 k0Var = (zj0.k0) bv4.n0.c(zj0.k0.class);
        j5 j5VarA = j5.f65901m.a(templateId);
        ((js0.o0) k0Var).fa(templateId, i16, j5VarA != null ? j5VarA.f65908i : null);
    }
}
