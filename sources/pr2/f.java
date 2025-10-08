package pr2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final e f330207d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f330208e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f330209f;

    /* renamed from: g, reason: collision with root package name */
    public static final f f330210g;

    /* renamed from: h, reason: collision with root package name */
    public static final f f330211h;

    /* renamed from: i, reason: collision with root package name */
    public static final f f330212i;

    /* renamed from: m, reason: collision with root package name */
    public static final f f330213m;

    /* renamed from: n, reason: collision with root package name */
    public static final f f330214n;

    /* renamed from: o, reason: collision with root package name */
    public static final f f330215o;

    /* renamed from: p, reason: collision with root package name */
    public static final f f330216p;

    /* renamed from: q, reason: collision with root package name */
    public static final f f330217q;

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ f[] f330218r;

    static {
        f fVar = new f("Unknown", 0);
        f330208e = fVar;
        f fVar2 = new f("VideoNotSupported", 1);
        f330209f = fVar2;
        f fVar3 = new f("VoIPNotEnabled", 2);
        f330210g = fVar3;
        f fVar4 = new f("UserInOtherBlacklist", 3);
        f330211h = fVar4;
        f fVar5 = new f("UserBusy", 4);
        f330212i = fVar5;
        f fVar6 = new f("NotInContact", 5);
        f330213m = fVar6;
        f fVar7 = new f("ServerOverload", 6);
        f330214n = fVar7;
        f fVar8 = new f("NetworkError", 7);
        f330215o = fVar8;
        f fVar9 = new f("UserNotOtherFriend", 8);
        f330216p = fVar9;
        f fVar10 = new f("UnSafeTalking", 9);
        f330217q = fVar10;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7, fVar8, fVar9, fVar10};
        f330218r = fVarArr;
        wh5.b.a(fVarArr);
        f330207d = new e(null);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f330218r.clone();
    }
}
