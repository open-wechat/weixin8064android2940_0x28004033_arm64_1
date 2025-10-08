package dv0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f216315d;

    /* renamed from: e, reason: collision with root package name */
    public static final g f216316e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f216317f;

    /* renamed from: g, reason: collision with root package name */
    public static final g f216318g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f216319h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ g[] f216320i;

    static {
        g gVar = new g("DoCmdAccNotReady", 0);
        f216315d = gVar;
        g gVar2 = new g("DoCmdEmptyResp", 1);
        f216316e = gVar2;
        g gVar3 = new g("DoCmdEmptyCmdList", 2);
        f216317f = gVar3;
        g gVar4 = new g("DoCmdProcessEnd", 3);
        f216318g = gVar4;
        g gVar5 = new g("AsyncProcessEnd", 4);
        f216319h = gVar5;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5};
        f216320i = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f216320i.clone();
    }
}
