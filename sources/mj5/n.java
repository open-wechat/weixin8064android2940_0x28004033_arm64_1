package mj5;

import cj5.p0;
import java.security.AccessControlException;
import java.util.HashMap;
import java.util.Map;
import lj5.m0;
import lj5.o0;
import ti5.x1;

/* loaded from: classes14.dex */
public class n implements o0 {

    /* renamed from: j */
    public static final boolean f305657j;

    /* renamed from: k */
    public static final Map f305658k;

    /* renamed from: a */
    public int[] f305659a = null;

    /* renamed from: b */
    public String f305660b = null;

    /* renamed from: c */
    public int f305661c = 0;

    /* renamed from: d */
    public String f305662d = null;

    /* renamed from: e */
    public String[] f305663e = null;

    /* renamed from: f */
    public String[] f305664f = null;

    /* renamed from: g */
    public String[] f305665g = null;

    /* renamed from: h */
    public b f305666h = null;

    /* renamed from: i */
    public String[] f305667i = null;

    static {
        try {
            f305657j = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            f305657j = false;
        }
        HashMap map = new HashMap();
        f305658k = map;
        map.put(sj5.b.l(new sj5.c("kotlin.jvm.internal.KotlinClass")), b.f305634h);
        map.put(sj5.b.l(new sj5.c("kotlin.jvm.internal.KotlinFileFacade")), b.f305635i);
        map.put(sj5.b.l(new sj5.c("kotlin.jvm.internal.KotlinMultifileClass")), b.f305637n);
        map.put(sj5.b.l(new sj5.c("kotlin.jvm.internal.KotlinMultifileClassPart")), b.f305638o);
        map.put(sj5.b.l(new sj5.c("kotlin.jvm.internal.KotlinSyntheticClass")), b.f305636m);
    }

    public static /* synthetic */ void c(int i16) {
        Object[] objArr = new Object[3];
        if (i16 != 1) {
            objArr[0] = "classId";
        } else {
            objArr[0] = oa.b.SOURCE;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor";
        objArr[2] = "visitAnnotation";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // lj5.o0
    public void a() {
    }

    @Override // lj5.o0
    public m0 b(sj5.b bVar, x1 x1Var) {
        b bVar2;
        if (bVar == null) {
            c(0);
            throw null;
        }
        if (x1Var == null) {
            c(1);
            throw null;
        }
        sj5.c cVarB = bVar.b();
        if (cVarB.equals(p0.f24323a)) {
            return new h(this, null);
        }
        if (cVarB.equals(p0.f24337o)) {
            return new j(this, null);
        }
        if (f305657j || this.f305666h != null || (bVar2 = (b) ((HashMap) f305658k).get(bVar)) == null) {
            return null;
        }
        this.f305666h = bVar2;
        return new m(this, null);
    }
}
