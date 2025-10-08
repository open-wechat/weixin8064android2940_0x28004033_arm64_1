package ux1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class d0 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ d0[] f376709d;

    static {
        d0[] d0VarArr = {new d0("PULL_TYPE_ENTER", 0, 0), new d0("PULL_TYPE_TOP", 1, 1), new d0("PULL_TYPE_BOTTOM", 2, 2), new d0("PULL_TYPE_PRE_FETCH", 3, 3), new d0("PULL_TYPE_REFRESH", 4, 4)};
        f376709d = d0VarArr;
        wh5.b.a(d0VarArr);
    }

    public d0(String str, int i16, int i17) {
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) f376709d.clone();
    }
}
