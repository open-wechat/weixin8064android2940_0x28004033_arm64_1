package ac5;

/* loaded from: classes3.dex */
public final class a extends Enum {

    /* renamed from: e */
    public static final a f2432e;

    /* renamed from: f */
    public static final a f2433f;

    /* renamed from: g */
    public static final a f2434g;

    /* renamed from: h */
    public static final a f2435h;

    /* renamed from: i */
    public static final a f2436i;

    /* renamed from: m */
    public static final a f2437m;

    /* renamed from: n */
    public static final a f2438n;

    /* renamed from: o */
    public static final /* synthetic */ a[] f2439o;

    /* renamed from: d */
    public final boolean f2440d;

    static {
        a aVar = new a("NON_DEFINE", 0, null, false, 3, null);
        a aVar2 = new a("MEMORY_VISITOR_PROCESS_STATE", 1, "\u5728\u76f4\u64ad\u95f4\u5185\u5404\u9636\u6bb5\u60c5\u51b5\u3002onLiveDeactivate \u65f6\u4e0a\u62a5\u3002old type is 2002", false, 2, null);
        f2432e = aVar2;
        a aVar3 = new a("MEMORY_VISITOR_EXIT_STATE", 2, "\u9000\u51fa\u540e\u7d2f\u8ba1\u4e00\u6bb5\u65f6\u95f4\u7684\u60c5\u51b5\u3002\u4efb\u52a1\u53ef\u80fd\u4f1a\u88ab\u7ec8\u6b62\u3002old type is 2003", false, 2, null);
        f2433f = aVar3;
        a aVar4 = new a("SUPER_DOWNLOAD_REPORT", 3, null, false, 3, null);
        a aVar5 = new a("POWER_VISITOR_PROCESS_RANGE_1_STATE", 4, "\u5728\u76f4\u64ad\u95f4\u5185\u7684\u80fd\u8017", false, 2, null);
        f2434g = aVar5;
        a aVar6 = new a("POWER_VISITOR_EXIT_RANGE_1_STATE", 5, "\u9000\u51fa\u76f4\u64ad\u540e\u7684\u80fd\u8017", false, 2, null);
        f2435h = aVar6;
        a aVar7 = new a("TRTC_MEMORY_PERFORMANCE_STATE", 6, "\u8fde\u9ea6\u671f\u95f4\u5185\u5b58", false, 2, null);
        a aVar8 = new a("TRTC_POWER_PERFORMANCE_STATE", 7, "\u8fde\u9ea6\u671f\u95f4\u529f\u8017", false, 2, null);
        f2436i = aVar8;
        a aVar9 = new a("ANCHOR_POWER", 8, "\u4e3b\u64ad\u5f00\u64ad\u80fd\u8017", true);
        f2437m = aVar9;
        a aVar10 = new a("ANCHOR_TEMPERATURE", 9, "\u4e3b\u64ad\u5f00\u64ad\u6e29\u5ea6", true);
        f2438n = aVar10;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10};
        f2439o = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, String str2, boolean z16) {
        super(str, i16);
        this.f2440d = z16;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f2439o.clone();
    }

    public /* synthetic */ a(String str, int i16, String str2, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        this(str, i16, (i17 & 1) != 0 ? "" : str2, (i17 & 2) != 0 ? false : z16);
    }
}
