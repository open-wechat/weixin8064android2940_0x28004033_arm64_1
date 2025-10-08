package l30;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final i f295503d;

    /* renamed from: e, reason: collision with root package name */
    public static final i f295504e;

    /* renamed from: f, reason: collision with root package name */
    public static final i f295505f;

    /* renamed from: g, reason: collision with root package name */
    public static final i f295506g;

    /* renamed from: h, reason: collision with root package name */
    public static final i f295507h;

    /* renamed from: i, reason: collision with root package name */
    public static final i f295508i;

    /* renamed from: m, reason: collision with root package name */
    public static final i f295509m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ i[] f295510n;

    static {
        i iVar = new i("Success", 0);
        f295503d = iVar;
        i iVar2 = new i("Cancel", 1);
        i iVar3 = new i("ParamsError", 2);
        f295504e = iVar3;
        i iVar4 = new i("MoveFileError", 3);
        f295505f = iVar4;
        i iVar5 = new i("DownloadError", 4);
        f295506g = iVar5;
        i iVar6 = new i("WxamToJpgError", 5);
        f295507h = iVar6;
        i iVar7 = new i("UploadError", 6);
        f295508i = iVar7;
        i iVar8 = new i("TimeoutError", 7);
        f295509m = iVar8;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8};
        f295510n = iVarArr;
        wh5.b.a(iVarArr);
    }

    public i(String str, int i16) {
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f295510n.clone();
    }
}
