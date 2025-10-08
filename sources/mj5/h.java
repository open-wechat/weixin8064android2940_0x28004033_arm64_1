package mj5;

import java.util.LinkedHashMap;
import lj5.m0;
import lj5.n0;

/* loaded from: classes14.dex */
public class h implements m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f305651a;

    public h(n nVar, d dVar) {
        this.f305651a = nVar;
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
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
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
        if (gVar == null) {
            return;
        }
        String strH = gVar.h();
        boolean zEquals = "k".equals(strH);
        n nVar = this.f305651a;
        if (zEquals) {
            if (obj instanceof Integer) {
                int iIntValue = ((Integer) obj).intValue();
                b.f305631e.getClass();
                b bVar = (b) ((LinkedHashMap) b.f305632f).get(Integer.valueOf(iIntValue));
                if (bVar == null) {
                    bVar = b.f305633g;
                }
                nVar.f305666h = bVar;
                return;
            }
            return;
        }
        if ("mv".equals(strH)) {
            if (obj instanceof int[]) {
                nVar.f305659a = (int[]) obj;
                return;
            }
            return;
        }
        if ("xs".equals(strH)) {
            if (obj instanceof String) {
                String str = (String) obj;
                if (str.isEmpty()) {
                    return;
                }
                nVar.f305660b = str;
                return;
            }
            return;
        }
        if ("xi".equals(strH)) {
            if (obj instanceof Integer) {
                nVar.f305661c = ((Integer) obj).intValue();
            }
        } else if ("pn".equals(strH) && (obj instanceof String)) {
            String str2 = (String) obj;
            if (str2.isEmpty()) {
                return;
            }
            nVar.f305662d = str2;
        }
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
        String strH = gVar != null ? gVar.h() : null;
        if ("d1".equals(strH)) {
            return new f(this);
        }
        if ("d2".equals(strH)) {
            return new g(this);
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
