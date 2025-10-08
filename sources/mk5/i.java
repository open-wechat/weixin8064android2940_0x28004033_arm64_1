package mk5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class i {

    /* renamed from: e, reason: collision with root package name */
    public static final i f305706e;

    /* renamed from: f, reason: collision with root package name */
    public static final i f305707f;

    /* renamed from: g, reason: collision with root package name */
    public static final i f305708g;

    /* renamed from: h, reason: collision with root package name */
    public static final i f305709h;

    /* renamed from: i, reason: collision with root package name */
    public static final i f305710i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ i[] f305711m;

    /* renamed from: d, reason: collision with root package name */
    public final String f305712d;

    static {
        i iVar = new i("CAPTURED_TYPE_SCOPE", 0, "No member resolution should be done on captured type, it used only during constraint system resolution");
        f305706e = iVar;
        i iVar2 = new i("INTEGER_LITERAL_TYPE_SCOPE", 1, "Scope for integer literal type (%s)");
        f305707f = iVar2;
        i iVar3 = new i("ERASED_RECEIVER_TYPE_SCOPE", 2, "Error scope for erased receiver type");
        i iVar4 = new i("SCOPE_FOR_ABBREVIATION_TYPE", 3, "Scope for abbreviation %s");
        f305708g = iVar4;
        i iVar5 = new i("STUB_TYPE_SCOPE", 4, "Scope for stub type %s");
        i iVar6 = new i("NON_CLASSIFIER_SUPER_TYPE_SCOPE", 5, "A scope for common supertype which is not a normal classifier");
        i iVar7 = new i("ERROR_TYPE_SCOPE", 6, "Scope for error type %s");
        f305709h = iVar7;
        i iVar8 = new i("UNSUPPORTED_TYPE_SCOPE", 7, "Scope for unsupported type %s");
        i iVar9 = new i("SCOPE_FOR_ERROR_CLASS", 8, "Error scope for class %s with arguments: %s");
        f305710i = iVar9;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9, new i("SCOPE_FOR_ERROR_RESOLUTION_CANDIDATE", 9, "Error resolution candidate for call %s")};
        f305711m = iVarArr;
        wh5.b.a(iVarArr);
    }

    public i(String str, int i16, String str2) {
        this.f305712d = str2;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f305711m.clone();
    }
}
