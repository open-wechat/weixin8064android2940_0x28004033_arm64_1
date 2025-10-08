package jp2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class q {

    /* renamed from: e, reason: collision with root package name */
    public static final q f281752e;

    /* renamed from: f, reason: collision with root package name */
    public static final q f281753f;

    /* renamed from: g, reason: collision with root package name */
    public static final q f281754g;

    /* renamed from: h, reason: collision with root package name */
    public static final q f281755h;

    /* renamed from: i, reason: collision with root package name */
    public static final q f281756i;

    /* renamed from: m, reason: collision with root package name */
    public static final q f281757m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ q[] f281758n;

    /* renamed from: d, reason: collision with root package name */
    public final String f281759d;

    static {
        q qVar = new q("IMG", 0, "\u5934\u56fe");
        f281752e = qVar;
        q qVar2 = new q("TITLE", 1, "\u5546\u54c1\u540d");
        f281753f = qVar2;
        q qVar3 = new q("LABEL", 2, "\u5546\u54c1\u6807\u7b7e");
        f281754g = qVar3;
        q qVar4 = new q("PRICE", 3, "\u5546\u54c1\u4ef7\u683c");
        f281755h = qVar4;
        q qVar5 = new q("PLATFORM_NAME", 4, "\u5e97\u94fa\u540d");
        f281756i = qVar5;
        q qVar6 = new q("EMPTY", 5, "\u7a7a\u89c6\u56fe");
        f281757m = qVar6;
        q[] qVarArr = {qVar, qVar2, qVar3, qVar4, qVar5, qVar6};
        f281758n = qVarArr;
        wh5.b.a(qVarArr);
    }

    public q(String str, int i16, String str2) {
        this.f281759d = str2;
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f281758n.clone();
    }
}
