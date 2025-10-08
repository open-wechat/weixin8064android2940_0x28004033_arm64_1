package lj5;

/* loaded from: classes5.dex */
public final class t0 {
    public t0(kotlin.jvm.internal.i iVar) {
    }

    public final u0 a(rj5.f signature) {
        kotlin.jvm.internal.o.g(signature, "signature");
        if (signature instanceof rj5.e) {
            String name = signature.c();
            String desc = signature.b();
            kotlin.jvm.internal.o.g(name, "name");
            kotlin.jvm.internal.o.g(desc, "desc");
            return new u0(name.concat(desc), null);
        }
        if (!(signature instanceof rj5.d)) {
            throw new oh5.j();
        }
        String name2 = signature.c();
        String desc2 = signature.b();
        kotlin.jvm.internal.o.g(name2, "name");
        kotlin.jvm.internal.o.g(desc2, "desc");
        return new u0(name2 + '#' + desc2, null);
    }
}
