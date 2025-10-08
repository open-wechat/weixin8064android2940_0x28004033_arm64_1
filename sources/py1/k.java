package py1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final k f331837d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f331838e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ k[] f331839f;

    static {
        k kVar = new k("broadcast", 0);
        f331837d = kVar;
        k kVar2 = new k("onDestroy", 1);
        f331838e = kVar2;
        k[] kVarArr = {kVar, kVar2};
        f331839f = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f331839f.clone();
    }
}
