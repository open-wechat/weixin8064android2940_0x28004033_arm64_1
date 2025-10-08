package b94;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class c3 {

    /* renamed from: d, reason: collision with root package name */
    public static final b3 f13453d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ c3[] f13454e;

    static {
        c3[] c3VarArr = {new c3("LoadNetFirstStart", 0, 1), new c3("LoadNetFirstFinish", 1, 2), new c3("RefreshStart", 2, 3), new c3("RefreshFinish", 3, 4), new c3("LoadNetMoreStart", 4, 5), new c3("LoadNetMoreFinish", 5, 6), new c3("MAX", 6, 6), new c3("MIN", 7, 1), new c3("COUNT", 8, 6)};
        f13454e = c3VarArr;
        wh5.b.a(c3VarArr);
        f13453d = new b3(null);
    }

    public c3(String str, int i16, int i17) {
    }

    public static c3 valueOf(String str) {
        return (c3) Enum.valueOf(c3.class, str);
    }

    public static c3[] values() {
        return (c3[]) f13454e.clone();
    }
}
