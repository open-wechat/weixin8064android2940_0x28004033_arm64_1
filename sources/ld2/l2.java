package ld2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class l2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ l2[] f297702d;

    static {
        l2[] l2VarArr = {new l2("LoadSo", 0, "LoadSo"), new l2("GetPlayResource", 1, "GetPlayResource"), new l2("ParsePlayResource", 2, "ParsePlayResource"), new l2("ConvertAccompanyResource", 3, "ConvertAccompanyResource"), new l2("RequestSing", 4, "RequestSing")};
        f297702d = l2VarArr;
        wh5.b.a(l2VarArr);
    }

    public l2(String str, int i16, String str2) {
    }

    public static l2 valueOf(String str) {
        return (l2) Enum.valueOf(l2.class, str);
    }

    public static l2[] values() {
        return (l2[]) f297702d.clone();
    }
}
