package av1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f9532d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f9533e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f9534f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f9535g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ b[] f9536h;

    static {
        b bVar = new b("RECORD_STATE_IDLE", 0);
        f9532d = bVar;
        b bVar2 = new b("RECORD_STATE_PREVIEW", 1);
        f9533e = bVar2;
        b bVar3 = new b("RECORD_STATE_PREVIEW_PAUSED", 2);
        b bVar4 = new b("RECORD_STATE_STARTED", 3);
        f9534f = bVar4;
        b bVar5 = new b("RECORD_STATE_STOP", 4);
        f9535g = bVar5;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5};
        f9536h = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f9536h.clone();
    }
}
