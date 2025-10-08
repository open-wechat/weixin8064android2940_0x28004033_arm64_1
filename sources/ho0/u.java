package ho0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class u {

    /* renamed from: d, reason: collision with root package name */
    public static final t f263600d;

    /* renamed from: e, reason: collision with root package name */
    public static final u f263601e;

    /* renamed from: f, reason: collision with root package name */
    public static final u f263602f;

    /* renamed from: g, reason: collision with root package name */
    public static final u f263603g;

    /* renamed from: h, reason: collision with root package name */
    public static final u f263604h;

    /* renamed from: i, reason: collision with root package name */
    public static final u f263605i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ u[] f263606m;

    static {
        u uVar = new u("RECOGNIZING_START", 0);
        f263601e = uVar;
        u uVar2 = new u("RECOGNIZING", 1);
        f263602f = uVar2;
        u uVar3 = new u("RECOGNIZING_PRE_STOP", 2);
        f263603g = uVar3;
        u uVar4 = new u("RECOGNIZED", 3);
        f263604h = uVar4;
        u uVar5 = new u("RECOGNITION_FAILED", 4);
        f263605i = uVar5;
        u[] uVarArr = {uVar, uVar2, uVar3, uVar4, uVar5};
        f263606m = uVarArr;
        wh5.b.a(uVarArr);
        f263600d = new t(null);
    }

    public u(String str, int i16) {
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f263606m.clone();
    }
}
