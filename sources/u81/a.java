package u81;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f371301d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f371302e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f371303f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f371304g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f371305h;

    /* renamed from: i, reason: collision with root package name */
    public static final a f371306i;

    /* renamed from: m, reason: collision with root package name */
    public static final a f371307m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ a[] f371308n;

    static {
        a aVar = new a("ACTION_EMPTY", 0);
        a aVar2 = new a("ACTION_ADD_DEVICE", 1);
        a aVar3 = new a("ACTION_REMOVE_DEVICE", 2);
        a aVar4 = new a("ACTION_UPDATE_DEVICE", 3);
        a aVar5 = new a("ACTION_SET_VOLUME", 4);
        a aVar6 = new a("ACTION_PLAYING", 5);
        f371301d = aVar6;
        a aVar7 = new a("ACTION_PAUSED", 6);
        f371302e = aVar7;
        a aVar8 = new a("ACTION_STOPPED", 7);
        f371303f = aVar8;
        a aVar9 = new a("ACTION_VOLUME", 8);
        f371304g = aVar9;
        a aVar10 = new a("ACTION_MUTE", 9);
        f371305h = aVar10;
        a aVar11 = new a("ACTION_PROGRESS", 10);
        f371306i = aVar11;
        a aVar12 = new a("ACTION_ERROR", 11);
        f371307m = aVar12;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12};
        f371308n = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f371308n.clone();
    }
}
