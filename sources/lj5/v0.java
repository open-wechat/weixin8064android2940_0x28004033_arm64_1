package lj5;

/* loaded from: classes14.dex */
public abstract class v0 {
    public static final String a(a1 a1Var, ti5.g classDescriptor, String jvmDescriptor) {
        String internalName;
        kotlin.jvm.internal.o.g(a1Var, "<this>");
        kotlin.jvm.internal.o.g(classDescriptor, "classDescriptor");
        kotlin.jvm.internal.o.g(jvmDescriptor, "jvmDescriptor");
        si5.d dVar = si5.d.f356677a;
        sj5.e eVarI = ak5.f.g(classDescriptor).i();
        kotlin.jvm.internal.o.f(eVarI, "toUnsafe(...)");
        sj5.b bVarG = dVar.g(eVarI);
        if (bVarG != null) {
            internalName = bk5.d.b(bVarG).e();
            kotlin.jvm.internal.o.f(internalName, "getInternalName(...)");
        } else {
            internalName = u.a(classDescriptor, c1.f298417a);
        }
        kotlin.jvm.internal.o.g(internalName, "internalName");
        return internalName + '.' + jvmDescriptor;
    }
}
