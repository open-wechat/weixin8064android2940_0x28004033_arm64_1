package ux1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ k[] f376748d;

    static {
        k[] kVarArr = {new k("SINGLE_CHAT", 0, 1), new k("GROUP_CHAT", 1, 2), new k("SNS", 2, 3), new k("JSAPI", 3, 4)};
        f376748d = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16, int i17) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f376748d.clone();
    }
}
