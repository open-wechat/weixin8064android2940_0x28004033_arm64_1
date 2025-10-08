package e30;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f218124d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f218125e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f218126f;

    /* renamed from: g, reason: collision with root package name */
    public static final f f218127g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ f[] f218128h;

    static {
        f fVar = new f("Success", 0);
        f218124d = fVar;
        f fVar2 = new f("DownloadError", 1);
        f218125e = fVar2;
        f fVar3 = new f("MoveFileError", 2);
        f218126f = fVar3;
        f fVar4 = new f("WxamToJpgError", 3);
        f218127g = fVar4;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4};
        f218128h = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f218128h.clone();
    }
}
