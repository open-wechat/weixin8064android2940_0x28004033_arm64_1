package mk5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class l {
    public static final l A;
    public static final l B;
    public static final l C;
    public static final l D;
    public static final l E;
    public static final l F;
    public static final l G;
    public static final l H;
    public static final l I;

    /* renamed from: J, reason: collision with root package name */
    public static final l f305723J;
    public static final l K;
    public static final /* synthetic */ l[] L;

    /* renamed from: f, reason: collision with root package name */
    public static final l f305724f;

    /* renamed from: g, reason: collision with root package name */
    public static final l f305725g;

    /* renamed from: h, reason: collision with root package name */
    public static final l f305726h;

    /* renamed from: i, reason: collision with root package name */
    public static final l f305727i;

    /* renamed from: m, reason: collision with root package name */
    public static final l f305728m;

    /* renamed from: n, reason: collision with root package name */
    public static final l f305729n;

    /* renamed from: o, reason: collision with root package name */
    public static final l f305730o;

    /* renamed from: p, reason: collision with root package name */
    public static final l f305731p;

    /* renamed from: q, reason: collision with root package name */
    public static final l f305732q;

    /* renamed from: r, reason: collision with root package name */
    public static final l f305733r;

    /* renamed from: s, reason: collision with root package name */
    public static final l f305734s;

    /* renamed from: t, reason: collision with root package name */
    public static final l f305735t;

    /* renamed from: u, reason: collision with root package name */
    public static final l f305736u;

    /* renamed from: v, reason: collision with root package name */
    public static final l f305737v;

    /* renamed from: w, reason: collision with root package name */
    public static final l f305738w;

    /* renamed from: x, reason: collision with root package name */
    public static final l f305739x;

    /* renamed from: y, reason: collision with root package name */
    public static final l f305740y;

    /* renamed from: z, reason: collision with root package name */
    public static final l f305741z;

    /* renamed from: d, reason: collision with root package name */
    public final String f305742d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f305743e;

    static {
        l lVar = new l("UNRESOLVED_TYPE", 0, "Unresolved type for %s", true);
        l lVar2 = new l("UNRESOLVED_TYPE_PARAMETER_TYPE", 1, "Unresolved type parameter type", true);
        l lVar3 = new l("UNRESOLVED_CLASS_TYPE", 2, "Unresolved class %s", true);
        l lVar4 = new l("UNRESOLVED_JAVA_CLASS", 3, "Unresolved java class %s", true);
        f305724f = lVar4;
        l lVar5 = new l("UNRESOLVED_DECLARATION", 4, "Unresolved declaration %s", true);
        l lVar6 = new l("UNRESOLVED_KCLASS_CONSTANT_VALUE", 5, "Unresolved type for %s (arrayDimensions=%s)", true);
        f305725g = lVar6;
        boolean z16 = false;
        int i16 = 2;
        kotlin.jvm.internal.i iVar = null;
        l lVar7 = new l("UNRESOLVED_TYPE_ALIAS", 6, "Unresolved type alias %s", z16, i16, iVar);
        l lVar8 = new l("RETURN_TYPE", 7, "Return type for %s cannot be resolved", false, 2, null);
        boolean z17 = false;
        int i17 = 2;
        kotlin.jvm.internal.i iVar2 = null;
        l lVar9 = new l("RETURN_TYPE_FOR_FUNCTION", 8, "Return type for function cannot be resolved", z17, i17, iVar2);
        f305726h = lVar9;
        l lVar10 = new l("RETURN_TYPE_FOR_PROPERTY", 9, "Return type for property %s cannot be resolved", false, 2, null);
        l lVar11 = new l("RETURN_TYPE_FOR_CONSTRUCTOR", 10, "Return type for constructor %s cannot be resolved", z17, i17, iVar2);
        boolean z18 = false;
        int i18 = 2;
        kotlin.jvm.internal.i iVar3 = null;
        l lVar12 = new l("IMPLICIT_RETURN_TYPE_FOR_FUNCTION", 11, "Implicit return type for function %s cannot be resolved", z18, i18, iVar3);
        l lVar13 = new l("IMPLICIT_RETURN_TYPE_FOR_PROPERTY", 12, "Implicit return type for property %s cannot be resolved", z17, i17, iVar2);
        l lVar14 = new l("IMPLICIT_RETURN_TYPE_FOR_PROPERTY_ACCESSOR", 13, "Implicit return type for property accessor %s cannot be resolved", z18, i18, iVar3);
        l lVar15 = new l("ERROR_TYPE_FOR_DESTRUCTURING_COMPONENT", 14, "%s() return type", z17, i17, iVar2);
        l lVar16 = new l("RECURSIVE_TYPE", 15, "Recursive type", z16, i16, iVar);
        l lVar17 = new l("RECURSIVE_TYPE_ALIAS", 16, "Recursive type alias %s", false, 2, null);
        f305727i = lVar17;
        l lVar18 = new l("RECURSIVE_ANNOTATION_TYPE", 17, "Recursive annotation's type", false, 2, null);
        l lVar19 = new l("CYCLIC_UPPER_BOUNDS", 18, "Cyclic upper bounds", false, 2, null);
        f305728m = lVar19;
        boolean z19 = false;
        int i19 = 2;
        kotlin.jvm.internal.i iVar4 = null;
        l lVar20 = new l("CYCLIC_SUPERTYPES", 19, "Cyclic supertypes", z19, i19, iVar4);
        f305729n = lVar20;
        l lVar21 = new l("UNINFERRED_LAMBDA_CONTEXT_RECEIVER_TYPE", 20, "Cannot infer a lambda context receiver type", false, 2, null);
        l lVar22 = new l("UNINFERRED_LAMBDA_PARAMETER_TYPE", 21, "Cannot infer a lambda parameter type", z19, i19, iVar4);
        f305730o = lVar22;
        l lVar23 = new l("UNINFERRED_TYPE_VARIABLE", 22, "Cannot infer a type variable %s", false, 2, null);
        f305731p = lVar23;
        l lVar24 = new l("RESOLUTION_ERROR_TYPE", 23, "Resolution error type (%s)", z19, i19, iVar4);
        l lVar25 = new l("ERROR_EXPECTED_TYPE", 24, "Error expected type", false, 2, null);
        l lVar26 = new l("ERROR_DATA_FLOW_TYPE", 25, "Error type for data flow", false, 2, null);
        l lVar27 = new l("ERROR_WHILE_RECONSTRUCTING_BARE_TYPE", 26, "Failed to reconstruct type %s", false, 2, null);
        boolean z26 = false;
        int i26 = 2;
        kotlin.jvm.internal.i iVar5 = null;
        boolean z27 = false;
        int i27 = 2;
        kotlin.jvm.internal.i iVar6 = null;
        l lVar28 = new l("UNABLE_TO_SUBSTITUTE_TYPE", 27, "Unable to substitute type (%s)", z27, i27, iVar6);
        f305732q = lVar28;
        l lVar29 = new l("DONT_CARE", 28, "Special DONT_CARE type", false, 2, null);
        f305733r = lVar29;
        l lVar30 = new l("STUB_TYPE", 29, "Stub type %s", z27, i27, iVar6);
        boolean z28 = false;
        int i28 = 2;
        kotlin.jvm.internal.i iVar7 = null;
        l lVar31 = new l("FUNCTION_PLACEHOLDER_TYPE", 30, "Function placeholder type (arguments: %s)", z28, i28, iVar7);
        l lVar32 = new l("TYPE_FOR_RESULT", 31, "Stubbed 'Result' type", false, 2, null);
        l lVar33 = new l("TYPE_FOR_COMPILER_EXCEPTION", 32, "Error type for a compiler exception while analyzing %s", z28, i28, iVar7);
        l lVar34 = new l("ERROR_FLEXIBLE_TYPE", 33, "Error java flexible type with id %s. (%s..%s)", z26, i26, iVar5);
        f305734s = lVar34;
        l lVar35 = new l("ERROR_RAW_TYPE", 34, "Error raw type %s", false, 2, null);
        f305735t = lVar35;
        l lVar36 = new l("TYPE_WITH_MISMATCHED_TYPE_ARGUMENTS_AND_PARAMETERS", 35, "Inconsistent type %s (parameters.size = %s, arguments.size = %s)", z26, i26, iVar5);
        boolean z29 = false;
        int i29 = 2;
        kotlin.jvm.internal.i iVar8 = null;
        l lVar37 = new l("ILLEGAL_TYPE_RANGE_FOR_DYNAMIC", 36, "Illegal type range for dynamic type %s..%s", false, 2, null);
        l lVar38 = new l("CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER", 37, "Unknown type parameter %s. Please try recompiling module containing \"%s\"", false, 2, null);
        f305736u = lVar38;
        boolean z36 = false;
        int i36 = 2;
        kotlin.jvm.internal.i iVar9 = null;
        l lVar39 = new l("CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME", 38, "Couldn't deserialize type parameter %s in %s", z36, i36, iVar9);
        f305737v = lVar39;
        l lVar40 = new l("INCONSISTENT_SUSPEND_FUNCTION", 39, "Inconsistent suspend function type in metadata with constructor %s", false, 2, null);
        f305738w = lVar40;
        l lVar41 = new l("UNEXPECTED_FLEXIBLE_TYPE_ID", 40, "Unexpected id of a flexible type %s. (%s..%s)", z36, i36, iVar9);
        l lVar42 = new l("UNKNOWN_TYPE", 41, "Unknown type", false, 2, null);
        f305739x = lVar42;
        l lVar43 = new l("NO_TYPE_SPECIFIED", 42, "No type specified for %s", z29, i29, iVar8);
        l lVar44 = new l("NO_TYPE_FOR_LOOP_RANGE", 43, "Loop range has no type", false, 2, null);
        l lVar45 = new l("NO_TYPE_FOR_LOOP_PARAMETER", 44, "Loop parameter has no type", z29, i29, iVar8);
        boolean z37 = false;
        int i37 = 2;
        kotlin.jvm.internal.i iVar10 = null;
        l lVar46 = new l("MISSED_TYPE_FOR_PARAMETER", 45, "Missed a type for a value parameter %s", z37, i37, iVar10);
        l lVar47 = new l("MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER", 46, "Missed a type argument for a type parameter %s", false, 2, null);
        f305740y = lVar47;
        boolean z38 = false;
        int i38 = 2;
        kotlin.jvm.internal.i iVar11 = null;
        l lVar48 = new l("PARSE_ERROR_ARGUMENT", 47, "Error type for parse error argument %s", z38, i38, iVar11);
        l lVar49 = new l("STAR_PROJECTION_IN_CALL", 48, "Error type for star projection directly passing as a call type argument", false, 2, null);
        l lVar50 = new l("PROHIBITED_DYNAMIC_TYPE", 49, "Dynamic type in a not allowed context", z38, i38, iVar11);
        l lVar51 = new l("NOT_ANNOTATION_TYPE_IN_ANNOTATION_CONTEXT", 50, "Not an annotation type %s in the annotation context", false, 2, null);
        l lVar52 = new l("UNIT_RETURN_TYPE_FOR_INC_DEC", 51, "Unit type returned by inc or dec", z29, i29, iVar8);
        l lVar53 = new l("RETURN_NOT_ALLOWED", 52, "Return not allowed", z37, i37, iVar10);
        l lVar54 = new l("UNRESOLVED_PARCEL_TYPE", 53, "Unresolved 'Parcel' type", true);
        l lVar55 = new l("KAPT_ERROR_TYPE", 54, "Kapt error type", false, 2, null);
        l lVar56 = new l("SYNTHETIC_ELEMENT_ERROR_TYPE", 55, "Error type for synthetic element", false, 2, null);
        l lVar57 = new l("AD_HOC_ERROR_TYPE_FOR_LIGHTER_CLASSES_RESOLVE", 56, "Error type in ad hoc resolve for lighter classes", false, 2, null);
        l lVar58 = new l("ERROR_EXPRESSION_TYPE", 57, "Error expression type", false, 2, null);
        boolean z39 = false;
        int i39 = 2;
        kotlin.jvm.internal.i iVar12 = null;
        l lVar59 = new l("ERROR_RECEIVER_TYPE", 58, "Error receiver type for %s", z39, i39, iVar12);
        l lVar60 = new l("ERROR_CONSTANT_VALUE", 59, "Error constant value %s", false, 2, null);
        f305741z = lVar60;
        l lVar61 = new l("EMPTY_CALLABLE_REFERENCE", 60, "Empty callable reference", z39, i39, iVar12);
        boolean z46 = false;
        int i46 = 2;
        kotlin.jvm.internal.i iVar13 = null;
        l lVar62 = new l("UNSUPPORTED_CALLABLE_REFERENCE_TYPE", 61, "Unsupported callable reference type %s", z46, i46, iVar13);
        l lVar63 = new l("TYPE_FOR_DELEGATION", 62, "Error delegation type for %s", z39, i39, iVar12);
        l lVar64 = new l("UNAVAILABLE_TYPE_FOR_DECLARATION", 63, "Type is unavailable for declaration %s", false, 2, null);
        l lVar65 = new l("ERROR_TYPE_PARAMETER", 64, "Error type parameter", false, 2, null);
        l lVar66 = new l("ERROR_TYPE_PROJECTION", 65, "Error type projection", false, 2, null);
        l lVar67 = new l("ERROR_SUPER_TYPE", 66, "Error super type", false, 2, null);
        l lVar68 = new l("SUPER_TYPE_FOR_ERROR_TYPE", 67, "Supertype of error type %s", z46, i46, iVar13);
        l lVar69 = new l("ERROR_PROPERTY_TYPE", 68, "Error property type", false, 2, null);
        A = lVar69;
        l lVar70 = new l("ERROR_CLASS", 69, "Error class", z46, i46, iVar13);
        B = lVar70;
        l lVar71 = new l("TYPE_FOR_ERROR_TYPE_CONSTRUCTOR", 70, "Type for error type constructor (%s)", false, 2, null);
        C = lVar71;
        l lVar72 = new l("INTERSECTION_OF_ERROR_TYPES", 71, "Intersection of error types %s", z46, i46, iVar13);
        D = lVar72;
        l lVar73 = new l("CANNOT_COMPUTE_ERASED_BOUND", 72, "Cannot compute erased upper bound of a type parameter %s", false, 2, null);
        E = lVar73;
        l lVar74 = new l("NOT_FOUND_UNSIGNED_TYPE", 73, "Unsigned type %s not found", false, 2, null);
        F = lVar74;
        l lVar75 = new l("ERROR_ENUM_TYPE", 74, "Not found the corresponding enum class for given enum entry %s.%s", z46, i46, iVar13);
        G = lVar75;
        l lVar76 = new l("NO_RECORDED_TYPE", 75, "Not found recorded type for %s", false, 2, null);
        H = lVar76;
        boolean z47 = false;
        int i47 = 2;
        kotlin.jvm.internal.i iVar14 = null;
        l lVar77 = new l("NOT_FOUND_DESCRIPTOR_FOR_FUNCTION", 76, "Descriptor not found for function %s", z47, i47, iVar14);
        boolean z48 = false;
        int i48 = 2;
        kotlin.jvm.internal.i iVar15 = null;
        l lVar78 = new l("NOT_FOUND_DESCRIPTOR_FOR_CLASS", 77, "Cannot build class type, descriptor not found for builder %s", z48, i48, iVar15);
        l lVar79 = new l("NOT_FOUND_DESCRIPTOR_FOR_TYPE_PARAMETER", 78, "Cannot build type parameter type, descriptor not found for builder %s", z47, i47, iVar14);
        l lVar80 = new l("UNMAPPED_ANNOTATION_TARGET_TYPE", 79, "Type for unmapped Java annotation target to Kotlin one", z48, i48, iVar15);
        I = lVar80;
        l lVar81 = new l("UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT", 80, "Unknown type for an array element of a java annotation argument", z47, i47, iVar14);
        f305723J = lVar81;
        l lVar82 = new l("NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION", 81, "No fqName for annotation %s", z46, i46, iVar13);
        K = lVar82;
        l[] lVarArr = {lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, lVar8, lVar9, lVar10, lVar11, lVar12, lVar13, lVar14, lVar15, lVar16, lVar17, lVar18, lVar19, lVar20, lVar21, lVar22, lVar23, lVar24, lVar25, lVar26, lVar27, lVar28, lVar29, lVar30, lVar31, lVar32, lVar33, lVar34, lVar35, lVar36, lVar37, lVar38, lVar39, lVar40, lVar41, lVar42, lVar43, lVar44, lVar45, lVar46, lVar47, lVar48, lVar49, lVar50, lVar51, lVar52, lVar53, lVar54, lVar55, lVar56, lVar57, lVar58, lVar59, lVar60, lVar61, lVar62, lVar63, lVar64, lVar65, lVar66, lVar67, lVar68, lVar69, lVar70, lVar71, lVar72, lVar73, lVar74, lVar75, lVar76, lVar77, lVar78, lVar79, lVar80, lVar81, lVar82, new l("NOT_FOUND_FQNAME", 82, "No fqName for %s", false, 2, null), new l("TYPE_FOR_GENERATED_ERROR_EXPRESSION", 83, "Type for generated error expression", z46, i46, iVar13)};
        L = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16, String str2, boolean z16) {
        this.f305742d = str2;
        this.f305743e = z16;
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) L.clone();
    }

    public /* synthetic */ l(String str, int i16, String str2, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        this(str, i16, str2, (i17 & 2) != 0 ? false : z16);
    }
}
