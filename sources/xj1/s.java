package xj1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class s {

    /* renamed from: d, reason: collision with root package name */
    public static final s f424087d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ s[] f424088e;

    static {
        s sVar = new s("RECEIVE", 0);
        f424087d = sVar;
        s[] sVarArr = {sVar, new s("GET_SESSION_ID", 1), new s("SELF_REPLY", 2), new s("FOR_TEST", 3)};
        f424088e = sVarArr;
        wh5.b.a(sVarArr);
    }

    public s(String str, int i16) {
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f424088e.clone();
    }
}
