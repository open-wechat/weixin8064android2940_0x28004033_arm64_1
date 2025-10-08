package do0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ c[] f215119d;

    static {
        c[] cVarArr = {new c("NO_USE", 0, 0), new c("MAAS_SDK", 1, 1), new c("VOIP_3A", 2, 2)};
        f215119d = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16, int i17) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f215119d.clone();
    }
}
