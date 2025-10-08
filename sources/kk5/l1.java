package kk5;

import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public final class l1 {

    /* renamed from: e */
    public static final k1 f291181e = new k1(null);

    /* renamed from: a */
    public final l1 f291182a;

    /* renamed from: b */
    public final ti5.d2 f291183b;

    /* renamed from: c */
    public final List f291184c;

    /* renamed from: d */
    public final Map f291185d;

    public l1(l1 l1Var, ti5.d2 d2Var, List list, Map map, kotlin.jvm.internal.i iVar) {
        this.f291182a = l1Var;
        this.f291183b = d2Var;
        this.f291184c = list;
        this.f291185d = map;
    }

    public final boolean a(ti5.d2 descriptor) {
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        if (!kotlin.jvm.internal.o.b(this.f291183b, descriptor)) {
            l1 l1Var = this.f291182a;
            if (!(l1Var != null ? l1Var.a(descriptor) : false)) {
                return false;
            }
        }
        return true;
    }
}
