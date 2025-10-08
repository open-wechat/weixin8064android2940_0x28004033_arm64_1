package cm3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f25265d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f25266e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ d[] f25267f;

    static {
        d dVar = new d("START_SOUND", 0);
        f25265d = dVar;
        d dVar2 = new d("ENDING_SOUND", 1);
        d dVar3 = new d("BAD_NET_SOUND", 2);
        d dVar4 = new d("CLOSE_SOUND", 3);
        f25266e = dVar4;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4};
        f25267f = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f25267f.clone();
    }
}
