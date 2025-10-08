package vs0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class a {

    /* renamed from: h, reason: collision with root package name */
    public static final a f385690h;

    /* renamed from: i, reason: collision with root package name */
    public static final a f385691i;

    /* renamed from: m, reason: collision with root package name */
    public static final a f385692m;

    /* renamed from: n, reason: collision with root package name */
    public static final a f385693n;

    /* renamed from: o, reason: collision with root package name */
    public static final a f385694o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ a[] f385695p;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f385696d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f385697e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f385698f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f385699g;

    static {
        a aVar = new a("MusicPanel", 0, false, false, true, false, 8, null);
        f385690h = aVar;
        boolean z16 = true;
        boolean z17 = false;
        boolean z18 = false;
        int i16 = 8;
        kotlin.jvm.internal.i iVar = null;
        a aVar2 = new a("MoreTemplatePanel", 1, z16, true, z17, z18, i16, iVar);
        f385691i = aVar2;
        a aVar3 = new a("MusicSearch", 2, false, false, false, false, 8, null);
        f385692m = aVar3;
        a aVar4 = new a("SegmentClip", 3, z16, false, z17, z18, i16, iVar);
        f385693n = aVar4;
        a aVar5 = new a("MusicPanelV2", 4, false, false, true, false);
        f385694o = aVar5;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5};
        f385695p = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, boolean z16, boolean z17, boolean z18, boolean z19) {
        this.f385696d = z16;
        this.f385697e = z17;
        this.f385698f = z18;
        this.f385699g = z19;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f385695p.clone();
    }

    public /* synthetic */ a(String str, int i16, boolean z16, boolean z17, boolean z18, boolean z19, int i17, kotlin.jvm.internal.i iVar) {
        this(str, i16, (i17 & 1) != 0 ? false : z16, (i17 & 2) != 0 ? false : z17, (i17 & 4) != 0 ? true : z18, (i17 & 8) != 0 ? true : z19);
    }
}
