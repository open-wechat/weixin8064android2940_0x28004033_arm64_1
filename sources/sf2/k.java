package sf2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final k f355436d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f355437e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ k[] f355438f;

    static {
        k kVar = new k("NORMAL", 0);
        f355436d = kVar;
        k kVar2 = new k("AT_CONTACT", 1);
        f355437e = kVar2;
        k[] kVarArr = {kVar, kVar2};
        f355438f = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f355438f.clone();
    }
}
