package mj5;

import lj5.m0;
import lj5.n0;

/* loaded from: classes14.dex */
public class j implements m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f305653a;

    public j(n nVar, d dVar) {
        this.f305653a = nVar;
    }

    public static /* synthetic */ void g(int i16) {
        Object[] objArr = new Object[3];
        if (i16 == 1) {
            objArr[0] = "enumClassId";
        } else if (i16 == 2) {
            objArr[0] = "enumEntryName";
        } else if (i16 != 3) {
            objArr[0] = "classLiteralValue";
        } else {
            objArr[0] = "classId";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor";
        if (i16 == 1 || i16 == 2) {
            objArr[2] = "visitEnum";
        } else if (i16 != 3) {
            objArr[2] = "visitClassLiteral";
        } else {
            objArr[2] = "visitAnnotation";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // lj5.m0
    public void a() {
    }

    @Override // lj5.m0
    public void b(sj5.g gVar, Object obj) {
    }

    @Override // lj5.m0
    public void c(sj5.g gVar, sj5.b bVar, sj5.g gVar2) {
        if (bVar == null) {
            g(1);
            throw null;
        }
        if (gVar2 != null) {
            return;
        }
        g(2);
        throw null;
    }

    @Override // lj5.m0
    public n0 d(sj5.g gVar) {
        if ("b".equals(gVar != null ? gVar.h() : null)) {
            return new i(this);
        }
        return null;
    }

    @Override // lj5.m0
    public m0 e(sj5.g gVar, sj5.b bVar) {
        if (bVar != null) {
            return null;
        }
        g(3);
        throw null;
    }

    @Override // lj5.m0
    public void f(sj5.g gVar, yj5.f fVar) {
        if (fVar != null) {
            return;
        }
        g(0);
        throw null;
    }
}
