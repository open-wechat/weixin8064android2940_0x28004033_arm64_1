package rr0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f348654d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f348655e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f348656f;

    static {
        b bVar = new b("ForWard", 0);
        f348654d = bVar;
        b bVar2 = new b("BackWard", 1);
        f348655e = bVar2;
        b[] bVarArr = {bVar, bVar2};
        f348656f = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f348656f.clone();
    }
}
