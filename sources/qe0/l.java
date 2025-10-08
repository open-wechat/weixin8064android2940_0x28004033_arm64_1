package qe0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f335902d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f335903e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f335904f;

    /* renamed from: g, reason: collision with root package name */
    public static final l f335905g;

    /* renamed from: h, reason: collision with root package name */
    public static final l f335906h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ l[] f335907i;

    static {
        l lVar = new l("BRUSH", 0);
        f335902d = lVar;
        l lVar2 = new l("MOSAIC", 1);
        f335903e = lVar2;
        l lVar3 = new l("CROP", 2);
        f335904f = lVar3;
        l lVar4 = new l("TEXT", 3);
        f335905g = lVar4;
        l lVar5 = new l("EMOJI", 4);
        f335906h = lVar5;
        l[] lVarArr = {lVar, lVar2, lVar3, lVar4, lVar5};
        f335907i = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16) {
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f335907i.clone();
    }
}
