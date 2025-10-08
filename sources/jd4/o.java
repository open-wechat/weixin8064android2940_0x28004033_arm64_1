package jd4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class o {

    /* renamed from: d, reason: collision with root package name */
    public static final o f279486d;

    /* renamed from: e, reason: collision with root package name */
    public static final o f279487e;

    /* renamed from: f, reason: collision with root package name */
    public static final o f279488f;

    /* renamed from: g, reason: collision with root package name */
    public static final o f279489g;

    /* renamed from: h, reason: collision with root package name */
    public static final o f279490h;

    /* renamed from: i, reason: collision with root package name */
    public static final o f279491i;

    /* renamed from: m, reason: collision with root package name */
    public static final o f279492m;

    /* renamed from: n, reason: collision with root package name */
    public static final o f279493n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ o[] f279494o;

    static {
        o oVar = new o("UNKOWN", 0);
        f279486d = oVar;
        o oVar2 = new o("HANGUP", 1);
        f279487e = oVar2;
        o oVar3 = new o("CANCEL", 2);
        f279488f = oVar3;
        o oVar4 = new o("SHUTDOWN", 3);
        f279489g = oVar4;
        o oVar5 = new o("ERROR", 4);
        f279490h = oVar5;
        o oVar6 = new o("PHONE_INTERRUPTER", 5);
        f279491i = oVar6;
        o oVar7 = new o("NO_RESP", 6);
        f279492m = oVar7;
        o oVar8 = new o("REJECT", 7);
        f279493n = oVar8;
        o[] oVarArr = {oVar, oVar2, oVar3, oVar4, oVar5, oVar6, oVar7, oVar8};
        f279494o = oVarArr;
        wh5.b.a(oVarArr);
    }

    public o(String str, int i16) {
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f279494o.clone();
    }
}
