package f1;

/* loaded from: classes12.dex */
public final class s3 {
    public s3(kotlin.jvm.internal.i iVar) {
    }

    public final c3.q0 a(c3.g0 textInputService, c3.e0 value, c3.e editProcessor, c3.l imeOptions, di5.l onValueChange, di5.l onImeActionPerformed) {
        kotlin.jvm.internal.o.g(textInputService, "textInputService");
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(editProcessor, "editProcessor");
        kotlin.jvm.internal.o.g(imeOptions, "imeOptions");
        kotlin.jvm.internal.o.g(onValueChange, "onValueChange");
        kotlin.jvm.internal.o.g(onImeActionPerformed, "onImeActionPerformed");
        r3 r3Var = new r3(editProcessor, onValueChange);
        c3.x xVar = textInputService.f19290a;
        c3.p0 p0Var = (c3.p0) xVar;
        p0Var.getClass();
        p0Var.f19323c = true;
        p0Var.f19326f = value;
        p0Var.f19327g = imeOptions;
        p0Var.f19324d = r3Var;
        p0Var.f19325e = onImeActionPerformed;
        ((zk5.o) p0Var.f19330j).g(c3.h0.StartInput);
        c3.q0 q0Var = new c3.q0(textInputService, xVar);
        textInputService.f19291b.set(q0Var);
        return q0Var;
    }
}
