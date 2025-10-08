package mj5;

import java.util.ArrayList;
import java.util.List;
import lj5.m0;
import lj5.n0;

/* loaded from: classes14.dex */
public abstract class e implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f305648a = new ArrayList();

    public static /* synthetic */ void f(int i16) {
        Object[] objArr = new Object[3];
        if (i16 == 1) {
            objArr[0] = "enumEntryName";
        } else if (i16 == 2) {
            objArr[0] = "classLiteralValue";
        } else if (i16 != 3) {
            objArr[0] = "enumClassId";
        } else {
            objArr[0] = "classId";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
        if (i16 == 2) {
            objArr[2] = "visitClassLiteral";
        } else if (i16 != 3) {
            objArr[2] = "visitEnum";
        } else {
            objArr[2] = "visitAnnotation";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // lj5.n0
    public void a() {
        g((String[]) ((ArrayList) this.f305648a).toArray(new String[0]));
    }

    @Override // lj5.n0
    public void b(sj5.b bVar, sj5.g gVar) {
        if (bVar == null) {
            f(0);
            throw null;
        }
        if (gVar != null) {
            return;
        }
        f(1);
        throw null;
    }

    @Override // lj5.n0
    public void c(Object obj) {
        if (obj instanceof String) {
            ((ArrayList) this.f305648a).add((String) obj);
        }
    }

    @Override // lj5.n0
    public m0 d(sj5.b bVar) {
        if (bVar != null) {
            return null;
        }
        f(3);
        throw null;
    }

    @Override // lj5.n0
    public void e(yj5.f fVar) {
        if (fVar != null) {
            return;
        }
        f(2);
        throw null;
    }

    public abstract void g(String[] strArr);
}
