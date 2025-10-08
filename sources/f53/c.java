package f53;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f225988d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f225989e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f225990f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f225991g;

    /* renamed from: h, reason: collision with root package name */
    public static final c f225992h;

    /* renamed from: i, reason: collision with root package name */
    public static final c f225993i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ c[] f225994m;

    static {
        c cVar = new c("UNKNOWN", 0);
        f225988d = cVar;
        c cVar2 = new c("PLAYING", 1);
        f225989e = cVar2;
        c cVar3 = new c("FIRST_FRAME_RENDER", 2);
        f225990f = cVar3;
        c cVar4 = new c("PAUSE", 3);
        f225991g = cVar4;
        c cVar5 = new c("BUFFER", 4);
        c cVar6 = new c("STOP", 5);
        f225992h = cVar6;
        c cVar7 = new c("ERROR", 6);
        f225993i = cVar7;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7};
        f225994m = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f225994m.clone();
    }
}
