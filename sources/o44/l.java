package o44;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f316492d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f316493e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f316494f;

    /* renamed from: g, reason: collision with root package name */
    public static final l f316495g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ l[] f316496h;

    static {
        l lVar = new l("Success", 0);
        f316492d = lVar;
        l lVar2 = new l("GoVerifyPwd", 1);
        f316493e = lVar2;
        l lVar3 = new l("GoTeenModeGuardianInfoUI", 2);
        f316494f = lVar3;
        l lVar4 = new l("Cancel", 3);
        f316495g = lVar4;
        l[] lVarArr = {lVar, lVar2, lVar3, lVar4};
        f316496h = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16) {
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f316496h.clone();
    }
}
