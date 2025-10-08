package k53;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class s {

    /* renamed from: d, reason: collision with root package name */
    public static final s f286373d;

    /* renamed from: e, reason: collision with root package name */
    public static final s f286374e;

    /* renamed from: f, reason: collision with root package name */
    public static final s f286375f;

    /* renamed from: g, reason: collision with root package name */
    public static final s f286376g;

    /* renamed from: h, reason: collision with root package name */
    public static final s f286377h;

    /* renamed from: i, reason: collision with root package name */
    public static final s f286378i;

    /* renamed from: m, reason: collision with root package name */
    public static final s f286379m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ s[] f286380n;

    static {
        s sVar = new s("IDLE", 0);
        f286373d = sVar;
        s sVar2 = new s("IDLE_VERTICAL_MOVE_ING", 1);
        f286374e = sVar2;
        s sVar3 = new s("PREVIEW_IDLE", 2);
        f286375f = sVar3;
        s sVar4 = new s("PREVIEW_SCALE_ING", 3);
        f286376g = sVar4;
        s sVar5 = new s("PREVIEW_SCALE_WAIT", 4);
        f286377h = sVar5;
        s sVar6 = new s("PREVIEW_MOVE_ING", 5);
        f286378i = sVar6;
        s sVar7 = new s("DRAG_EXIT_ING", 6);
        f286379m = sVar7;
        s[] sVarArr = {sVar, sVar2, sVar3, sVar4, sVar5, sVar6, sVar7};
        f286380n = sVarArr;
        wh5.b.a(sVarArr);
    }

    public s(String str, int i16) {
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f286380n.clone();
    }
}
