package jc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f279050d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f279051e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f279052f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f279053g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ b[] f279054h;

    static {
        b bVar = new b("SUCCESS", 0);
        f279050d = bVar;
        b bVar2 = new b("FAILURE", 1);
        f279051e = bVar2;
        b bVar3 = new b("RETRY", 2);
        f279052f = bVar3;
        b bVar4 = new b("CANCELED", 3);
        f279053g = bVar4;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4};
        f279054h = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f279054h.clone();
    }
}
