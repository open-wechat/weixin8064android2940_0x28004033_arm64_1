package vh0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final k f381712d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f381713e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ k[] f381714f;

    static {
        k kVar = new k("NORMAL_MODE", 0);
        f381712d = kVar;
        k kVar2 = new k("AUDIO_MODE", 1);
        f381713e = kVar2;
        k[] kVarArr = {kVar, kVar2};
        f381714f = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f381714f.clone();
    }
}
