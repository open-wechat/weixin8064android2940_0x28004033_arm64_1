package r75;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f343020d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f343021e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ d[] f343022f;

    static {
        d dVar = new d("Start", 0);
        f343020d = dVar;
        d dVar2 = new d("End", 1);
        f343021e = dVar2;
        d[] dVarArr = {dVar, dVar2};
        f343022f = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f343022f.clone();
    }
}
