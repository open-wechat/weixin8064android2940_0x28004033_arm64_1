package si5;

/* loaded from: classes14.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f356692a = new e();

    public static ti5.g b(e eVar, sj5.c fqName, qi5.o builtIns, Integer num, int i16, Object obj) {
        sj5.b bVarF;
        if ((i16 & 4) != 0) {
            num = null;
        }
        eVar.getClass();
        kotlin.jvm.internal.o.g(fqName, "fqName");
        kotlin.jvm.internal.o.g(builtIns, "builtIns");
        if (num == null || !kotlin.jvm.internal.o.b(fqName, d.f356683g)) {
            bVarF = d.f356677a.f(fqName);
        } else {
            bVarF = new sj5.b(qi5.x.f337566k, sj5.g.k("Function" + num.intValue()));
        }
        if (bVarF != null) {
            return builtIns.j(bVarF.b());
        }
        return null;
    }

    public final ti5.g a(ti5.g readOnly) {
        kotlin.jvm.internal.o.g(readOnly, "readOnly");
        sj5.e eVarG = wj5.i.g(readOnly);
        d dVar = d.f356677a;
        sj5.c cVar = (sj5.c) d.f356688l.get(eVarG);
        if (cVar != null) {
            ti5.g gVarJ = ak5.f.e(readOnly).j(cVar);
            kotlin.jvm.internal.o.f(gVarJ, "getBuiltInClassByFqName(...)");
            return gVarJ;
        }
        throw new IllegalArgumentException("Given class " + readOnly + " is not a read-only collection");
    }
}
