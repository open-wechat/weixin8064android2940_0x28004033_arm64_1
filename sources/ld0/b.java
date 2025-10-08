package ld0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f297489d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f297490e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f297491f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f297492g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ b[] f297493h;

    static {
        b bVar = new b("NONE", 0);
        f297489d = bVar;
        b bVar2 = new b("LEFT", 1);
        f297490e = bVar2;
        b bVar3 = new b("RIGHT", 2);
        f297491f = bVar3;
        b bVar4 = new b("BOTH", 3);
        f297492g = bVar4;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4};
        f297493h = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f297493h.clone();
    }
}
