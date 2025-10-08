package a43;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f954d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f955e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f956f;

    /* renamed from: g, reason: collision with root package name */
    public static final l f957g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ l[] f958h;

    static {
        l lVar = new l("IPCMBExternalActionCheckEnvironment", 0);
        f954d = lVar;
        l lVar2 = new l("IPCMBExternalActionRegister", 1);
        f955e = lVar2;
        l lVar3 = new l("IPCMBExternalActionUnRegister", 2);
        f956f = lVar3;
        l lVar4 = new l("IPCMBExternalActionOperate", 3);
        f957g = lVar4;
        l[] lVarArr = {lVar, lVar2, lVar3, lVar4};
        f958h = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16) {
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f958h.clone();
    }
}
