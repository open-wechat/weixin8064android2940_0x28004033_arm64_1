package qa2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f334073d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f334074e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f334075f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ l[] f334076g;

    static {
        l lVar = new l("NORMAL_MIC_FOCUS", 0);
        f334073d = lVar;
        l lVar2 = new l("VISITOR_SCRREN_SHARE", 1);
        f334074e = lVar2;
        l lVar3 = new l("ANCHOR_SCRREN_SHARE", 2);
        f334075f = lVar3;
        l[] lVarArr = {lVar, lVar2, lVar3};
        f334076g = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16) {
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f334076g.clone();
    }
}
