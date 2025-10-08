package qn2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f338175d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f338176e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f338177f;

    static {
        b bVar = new b("Thumb", 0);
        f338175d = bVar;
        b bVar2 = new b("Heart", 1);
        f338176e = bVar2;
        b[] bVarArr = {bVar, bVar2};
        f338177f = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f338177f.clone();
    }
}
