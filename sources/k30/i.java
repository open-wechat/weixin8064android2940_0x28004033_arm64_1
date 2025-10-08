package k30;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final i f285966d;

    /* renamed from: e, reason: collision with root package name */
    public static final i f285967e;

    /* renamed from: f, reason: collision with root package name */
    public static final i f285968f;

    /* renamed from: g, reason: collision with root package name */
    public static final i f285969g;

    /* renamed from: h, reason: collision with root package name */
    public static final i f285970h;

    /* renamed from: i, reason: collision with root package name */
    public static final i f285971i;

    /* renamed from: m, reason: collision with root package name */
    public static final i f285972m;

    /* renamed from: n, reason: collision with root package name */
    public static final i f285973n;

    /* renamed from: o, reason: collision with root package name */
    public static final i f285974o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ i[] f285975p;

    static {
        i iVar = new i("Success", 0);
        f285966d = iVar;
        i iVar2 = new i("Cancel", 1);
        f285967e = iVar2;
        i iVar3 = new i("MsgDelete", 2);
        f285968f = iVar3;
        i iVar4 = new i("RespNull", 3);
        f285969g = iVar4;
        i iVar5 = new i("CgiError", 4);
        f285970h = iVar5;
        i iVar6 = new i("PrepareError", 5);
        f285971i = iVar6;
        i iVar7 = new i("UploadError", 6);
        f285972m = iVar7;
        i iVar8 = new i("AlreadyUploadingError", 7);
        f285973n = iVar8;
        i iVar9 = new i("AlreadySendError", 8);
        f285974o = iVar9;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9};
        f285975p = iVarArr;
        wh5.b.a(iVarArr);
    }

    public i(String str, int i16) {
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f285975p.clone();
    }
}
