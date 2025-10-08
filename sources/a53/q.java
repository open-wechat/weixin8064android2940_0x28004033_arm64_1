package a53;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class q {

    /* renamed from: e, reason: collision with root package name */
    public static final q f1250e;

    /* renamed from: f, reason: collision with root package name */
    public static final q f1251f;

    /* renamed from: g, reason: collision with root package name */
    public static final q f1252g;

    /* renamed from: h, reason: collision with root package name */
    public static final q f1253h;

    /* renamed from: i, reason: collision with root package name */
    public static final q f1254i;

    /* renamed from: m, reason: collision with root package name */
    public static final q f1255m;

    /* renamed from: n, reason: collision with root package name */
    public static final q f1256n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ q[] f1257o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ wh5.a f1258p;

    /* renamed from: d, reason: collision with root package name */
    public final int f1259d;

    static {
        q qVar = new q("SHARE_TO_FRIENDS", 0, 0);
        f1250e = qVar;
        q qVar2 = new q("SAVE_LOCAL", 1, 1);
        f1251f = qVar2;
        q qVar3 = new q("ADD_FAVORITE", 2, 2);
        f1252g = qVar3;
        q qVar4 = new q("CODE_RECOGNITION", 3, 3);
        q qVar5 = new q("EDIT", 4, 6);
        f1253h = qVar5;
        q qVar6 = new q("TRANSLATE", 5, 7);
        f1254i = qVar6;
        q qVar7 = new q("SHARE_TO_SNS", 6, 10);
        q qVar8 = new q("TEXT_OCR", 7, 12);
        q qVar9 = new q("DELETE", 8, 13);
        f1255m = qVar9;
        q qVar10 = new q("PHOTO_WALL", 9, 20);
        f1256n = qVar10;
        q[] qVarArr = {qVar, qVar2, qVar3, qVar4, qVar5, qVar6, qVar7, qVar8, qVar9, qVar10};
        f1257o = qVarArr;
        f1258p = wh5.b.a(qVarArr);
    }

    public q(String str, int i16, int i17) {
        this.f1259d = i17;
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f1257o.clone();
    }
}
