package gj4;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class d3 {

    /* renamed from: a */
    public static final d3 f247364a = new d3();

    /* renamed from: b */
    public static final List f247365b = new ArrayList();

    /* renamed from: c */
    public static final c3 f247366c = c3.f247353b;

    public final boolean a(j env, y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        i iVarF = env.f247399d.f();
        if (iVarF != null && iVarF.b(env, msg) && iVarF.a(env, msg)) {
            return true;
        }
        for (i iVar : f247365b) {
            if (iVar.b(env, msg) && iVar.a(env, msg)) {
                return true;
            }
        }
        c3 c3Var = f247366c;
        return c3Var.b(env, msg) && c3Var.a(env, msg);
    }
}
