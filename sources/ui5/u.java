package ui5;

import java.util.ArrayList;
import java.util.HashMap;
import ph5.b0;
import ph5.c0;
import ph5.c1;
import ph5.n0;
import ph5.z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class u {
    public static final u A;
    public static final u B;
    public static final u C;
    public static final /* synthetic */ u[] D;

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f373319e;

    /* renamed from: f, reason: collision with root package name */
    public static final u f373320f;

    /* renamed from: g, reason: collision with root package name */
    public static final u f373321g;

    /* renamed from: h, reason: collision with root package name */
    public static final u f373322h;

    /* renamed from: i, reason: collision with root package name */
    public static final u f373323i;

    /* renamed from: m, reason: collision with root package name */
    public static final u f373324m;

    /* renamed from: n, reason: collision with root package name */
    public static final u f373325n;

    /* renamed from: o, reason: collision with root package name */
    public static final u f373326o;

    /* renamed from: p, reason: collision with root package name */
    public static final u f373327p;

    /* renamed from: q, reason: collision with root package name */
    public static final u f373328q;

    /* renamed from: r, reason: collision with root package name */
    public static final u f373329r;

    /* renamed from: s, reason: collision with root package name */
    public static final u f373330s;

    /* renamed from: t, reason: collision with root package name */
    public static final u f373331t;

    /* renamed from: u, reason: collision with root package name */
    public static final u f373332u;

    /* renamed from: v, reason: collision with root package name */
    public static final u f373333v;

    /* renamed from: w, reason: collision with root package name */
    public static final u f373334w;

    /* renamed from: x, reason: collision with root package name */
    public static final u f373335x;

    /* renamed from: y, reason: collision with root package name */
    public static final u f373336y;

    /* renamed from: z, reason: collision with root package name */
    public static final u f373337z;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f373338d;

    static {
        u uVar = new u("CLASS", 0, "class", 0 == true ? 1 : 0, 2, null);
        f373320f = uVar;
        u uVar2 = new u("ANNOTATION_CLASS", 1, "annotation class", false, 2, null);
        f373321g = uVar2;
        u uVar3 = new u("TYPE_PARAMETER", 2, "type parameter", false);
        f373322h = uVar3;
        u uVar4 = new u("PROPERTY", 3, "property", false, 2, null);
        f373323i = uVar4;
        boolean z16 = false;
        int i16 = 2;
        kotlin.jvm.internal.i iVar = null;
        u uVar5 = new u("FIELD", 4, "field", false, 2, null);
        f373324m = uVar5;
        boolean z17 = false;
        int i17 = 2;
        kotlin.jvm.internal.i iVar2 = null;
        u uVar6 = new u("LOCAL_VARIABLE", 5, "local variable", z17, i17, iVar2);
        f373325n = uVar6;
        u uVar7 = new u("VALUE_PARAMETER", 6, "value parameter", z16, i16, iVar);
        f373326o = uVar7;
        u uVar8 = new u("CONSTRUCTOR", 7, "constructor", false, 2, null);
        f373327p = uVar8;
        u uVar9 = new u("FUNCTION", 8, "function", false, 2, null);
        f373328q = uVar9;
        u uVar10 = new u("PROPERTY_GETTER", 9, "getter", z17, i17, iVar2);
        f373329r = uVar10;
        u uVar11 = new u("PROPERTY_SETTER", 10, "setter", z16, i16, iVar);
        f373330s = uVar11;
        u uVar12 = new u("TYPE", 11, "type usage", false);
        f373331t = uVar12;
        u uVar13 = new u("EXPRESSION", 12, "expression", false);
        u uVar14 = new u("FILE", 13, "file", false);
        f373332u = uVar14;
        u uVar15 = new u("TYPEALIAS", 14, "typealias", false);
        u uVar16 = new u("TYPE_PROJECTION", 15, "type projection", false);
        u uVar17 = new u("STAR_PROJECTION", 16, "star projection", false);
        u uVar18 = new u("PROPERTY_PARAMETER", 17, "property constructor parameter", false);
        u uVar19 = new u("CLASS_ONLY", 18, "class", false);
        f373333v = uVar19;
        u uVar20 = new u("OBJECT", 19, "object", false);
        f373334w = uVar20;
        u uVar21 = new u("STANDALONE_OBJECT", 20, "standalone object", false);
        f373335x = uVar21;
        u uVar22 = new u("COMPANION_OBJECT", 21, "companion object", false);
        f373336y = uVar22;
        u uVar23 = new u("INTERFACE", 22, "interface", false);
        f373337z = uVar23;
        u uVar24 = new u("ENUM_CLASS", 23, "enum class", false);
        A = uVar24;
        u uVar25 = new u("ENUM_ENTRY", 24, "enum entry", false);
        B = uVar25;
        u uVar26 = new u("LOCAL_CLASS", 25, "local class", false);
        C = uVar26;
        u[] uVarArr = {uVar, uVar2, uVar3, uVar4, uVar5, uVar6, uVar7, uVar8, uVar9, uVar10, uVar11, uVar12, uVar13, uVar14, uVar15, uVar16, uVar17, uVar18, uVar19, uVar20, uVar21, uVar22, uVar23, uVar24, uVar25, uVar26, new u("LOCAL_FUNCTION", 26, "local function", false), new u("MEMBER_FUNCTION", 27, "member function", false), new u("TOP_LEVEL_FUNCTION", 28, "top level function", false), new u("MEMBER_PROPERTY", 29, "member property", false), new u("MEMBER_PROPERTY_WITH_BACKING_FIELD", 30, "member property with backing field", false), new u("MEMBER_PROPERTY_WITH_DELEGATE", 31, "member property with delegate", false), new u("MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE", 32, "member property without backing field or delegate", false), new u("TOP_LEVEL_PROPERTY", 33, "top level property", false), new u("TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD", 34, "top level property with backing field", false), new u("TOP_LEVEL_PROPERTY_WITH_DELEGATE", 35, "top level property with delegate", false), new u("TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE", 36, "top level property without backing field or delegate", false), new u("BACKING_FIELD", 37, "backing field", false, 2, null), new u("INITIALIZER", 38, "initializer", false), new u("DESTRUCTURING_DECLARATION", 39, "destructuring declaration", false), new u("LAMBDA_EXPRESSION", 40, "lambda expression", false), new u("ANONYMOUS_FUNCTION", 41, "anonymous function", false), new u("OBJECT_LITERAL", 42, "object literal", false)};
        D = uVarArr;
        wh5.b.a(uVarArr);
        f373319e = new HashMap();
        for (u uVar27 : values()) {
            f373319e.put(uVar27.name(), uVar27);
        }
        u[] uVarArrValues = values();
        ArrayList arrayList = new ArrayList();
        for (u uVar28 : uVarArrValues) {
            if (uVar28.f373338d) {
                arrayList.add(uVar28);
            }
        }
        n0.V0(arrayList);
        z.y0(values());
        u uVar29 = f373321g;
        u uVar30 = f373320f;
        c0.i(uVar29, uVar30);
        c0.i(C, uVar30);
        c0.i(f373333v, uVar30);
        u uVar31 = f373336y;
        u uVar32 = f373334w;
        c0.i(uVar31, uVar32, uVar30);
        c0.i(f373335x, uVar32, uVar30);
        c0.i(f373337z, uVar30);
        c0.i(A, uVar30);
        u uVar33 = B;
        u uVar34 = f373323i;
        u uVar35 = f373324m;
        c0.i(uVar33, uVar34, uVar35);
        u uVar36 = f373330s;
        b0.c(uVar36);
        u uVar37 = f373329r;
        b0.c(uVar37);
        b0.c(f373328q);
        u uVar38 = f373332u;
        b0.c(uVar38);
        e eVar = e.f373292n;
        u uVar39 = f373326o;
        c1.j(new oh5.l(eVar, uVar39), new oh5.l(e.f373286e, uVar35), new oh5.l(e.f373288g, uVar34), new oh5.l(e.f373287f, uVar38), new oh5.l(e.f373289h, uVar37), new oh5.l(e.f373290i, uVar36), new oh5.l(e.f373291m, uVar39), new oh5.l(e.f373293o, uVar39), new oh5.l(e.f373294p, uVar35));
    }

    public u(String str, int i16, String str2, boolean z16) {
        this.f373338d = z16;
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) D.clone();
    }

    public /* synthetic */ u(String str, int i16, String str2, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        this(str, i16, str2, (i17 & 2) != 0 ? true : z16);
    }
}
