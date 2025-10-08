package qe0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class h {

    /* renamed from: d, reason: collision with root package name */
    public static final h f335878d;

    /* renamed from: e, reason: collision with root package name */
    public static final h f335879e;

    /* renamed from: f, reason: collision with root package name */
    public static final h f335880f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ h[] f335881g;

    static {
        h hVar = new h("NONE", 0);
        f335878d = hVar;
        h hVar2 = new h("BRUSH", 1);
        f335879e = hVar2;
        h hVar3 = new h("BRUSH_ERASER", 2);
        f335880f = hVar3;
        h[] hVarArr = {hVar, hVar2, hVar3};
        f335881g = hVarArr;
        wh5.b.a(hVarArr);
    }

    public h(String str, int i16) {
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f335881g.clone();
    }
}
