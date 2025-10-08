package c80;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f20644d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f20645e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f20646f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f20647g;

    /* renamed from: h, reason: collision with root package name */
    public static final d f20648h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ d[] f20649i;

    static {
        d dVar = new d("Success", 0);
        f20644d = dVar;
        d dVar2 = new d("XmlError", 1);
        f20645e = dVar2;
        d dVar3 = new d("DownloadError", 2);
        f20646f = dVar3;
        d dVar4 = new d("UploadFileNotExist", 3);
        f20647g = dVar4;
        d dVar5 = new d("UploadError", 4);
        f20648h = dVar5;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5};
        f20649i = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f20649i.clone();
    }
}
