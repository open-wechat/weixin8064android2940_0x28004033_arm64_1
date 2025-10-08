package ho0;

import java.util.List;
import wq4.o34;

/* loaded from: classes12.dex */
public final class g0 implements eo0.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f263533a;

    public g0(o0 o0Var) {
        this.f263533a = o0Var;
    }

    @Override // eo0.l
    public void a(String groupID, o34 o34Var) {
        Object json;
        kotlin.jvm.internal.o.g(groupID, "groupID");
        if (o34Var != null && (json = o34Var.toJSON()) != null) {
            json.toString();
        }
        o0 o0Var = this.f263533a;
        o0Var.f263573e.b(groupID, o34Var, true, new f0(o34Var));
        List listA = o0Var.f263573e.a();
        if (listA != null) {
            o0Var.f263571c.c(listA);
        }
        io0.d dVar = o0Var.f263574f;
        dVar.getClass();
        dVar.f271474c.removeMessages(100, groupID);
    }

    @Override // eo0.l
    public void onCancel() {
        this.f263533a.f263571c.onCancel();
    }
}
