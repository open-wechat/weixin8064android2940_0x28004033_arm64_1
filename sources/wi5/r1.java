package wi5;

import ti5.l2;
import ti5.x1;

/* loaded from: classes14.dex */
public final class r1 extends s1 {

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f392413r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(ti5.b containingDeclaration, l2 l2Var, int i16, ui5.k annotations, sj5.g name, kk5.o0 outType, boolean z16, boolean z17, boolean z18, kk5.o0 o0Var, x1 source, di5.a destructuringVariables) {
        super(containingDeclaration, l2Var, i16, annotations, name, outType, z16, z17, z18, o0Var, source);
        kotlin.jvm.internal.o.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.o.g(annotations, "annotations");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(outType, "outType");
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(destructuringVariables, "destructuringVariables");
        this.f392413r = oh5.h.a(destructuringVariables);
    }

    @Override // wi5.s1, ti5.l2
    public l2 Q(ti5.b newOwner, sj5.g newName, int i16) {
        kotlin.jvm.internal.o.g(newOwner, "newOwner");
        kotlin.jvm.internal.o.g(newName, "newName");
        ui5.k annotations = getAnnotations();
        kotlin.jvm.internal.o.f(annotations, "<get-annotations>(...)");
        kk5.o0 type = getType();
        kotlin.jvm.internal.o.f(type, "getType(...)");
        return new r1(newOwner, null, i16, annotations, newName, type, s0(), this.f392419n, this.f392420o, this.f392421p, x1.f364928a, new q1(this));
    }
}
