package v64;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f379454d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f379455e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f379456f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b[] f379457g;

    static {
        b bVar = new b("Unknown", 0);
        f379454d = bVar;
        b bVar2 = new b("Image", 1);
        f379455e = bVar2;
        b bVar3 = new b("Video", 2);
        f379456f = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        f379457g = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f379457g.clone();
    }
}
