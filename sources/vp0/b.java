package vp0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f385288e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f385289f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b[] f385290g;

    /* renamed from: d, reason: collision with root package name */
    public final int f385291d;

    static {
        b bVar = new b("FancyText", 0, 2);
        f385288e = bVar;
        b bVar2 = new b("WhenWhere", 1, 3);
        f385289f = bVar2;
        b[] bVarArr = {bVar, bVar2, new b("Emotion", 2, com.tencent.maas.material.g.values().length + 1)};
        f385290g = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16, int i17) {
        this.f385291d = i17;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f385290g.clone();
    }
}
