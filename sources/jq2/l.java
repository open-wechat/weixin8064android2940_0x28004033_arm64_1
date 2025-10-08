package jq2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f282155d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f282156e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f282157f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ l[] f282158g;

    static {
        l lVar = new l("FaceFlashVideoCDNUploadType_NoNeed", 0);
        f282155d = lVar;
        l lVar2 = new l("FaceFlashVideoCDNUploadType_Upload", 1);
        f282156e = lVar2;
        l lVar3 = new l("FaceFlashVideoCDNUploadType_LateUpload", 2);
        f282157f = lVar3;
        l[] lVarArr = {lVar, lVar2, lVar3};
        f282158g = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16) {
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f282158g.clone();
    }
}
