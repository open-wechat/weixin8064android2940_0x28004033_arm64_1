package j42;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f276613d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f276614e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f276615f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f276616g;

    /* renamed from: h, reason: collision with root package name */
    public static final d f276617h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ d[] f276618i;

    static {
        d dVar = new d("toLocal", 0, "toLocal");
        d dVar2 = new d("toStream", 1, "toStream");
        d dVar3 = new d("onAttachedToRecyclerView", 2, "onAttachedToRecyclerView");
        f276613d = dVar3;
        d dVar4 = new d("onDetachedFromRecyclerView", 3, "onDetachedFromRecyclerView");
        f276614e = dVar4;
        d dVar5 = new d("onBindViewHolder", 4, "onBindViewHolder");
        f276615f = dVar5;
        d dVar6 = new d("onViewRecycled", 5, "onViewRecycled");
        f276616g = dVar6;
        d dVar7 = new d("onFeedSelected", 6, "onFeedSelected");
        f276617h = dVar7;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, new d("resetContextInStream", 7, "resetContextInStream")};
        f276618i = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16, String str2) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f276618i.clone();
    }
}
