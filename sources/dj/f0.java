package dj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f0[] f211833d;

    static {
        f0[] f0VarArr = {new f0("SaveSuccess", 0, 0), new f0("AidNotFound", 1, 1), new f0("AdInfoNotFound", 2, 2), new f0("PosIdNotMatch", 3, 3)};
        f211833d = f0VarArr;
        wh5.b.a(f0VarArr);
    }

    public f0(String str, int i16, int i17) {
    }

    public static f0 valueOf(String str) {
        return (f0) Enum.valueOf(f0.class, str);
    }

    public static f0[] values() {
        return (f0[]) f211833d.clone();
    }
}
