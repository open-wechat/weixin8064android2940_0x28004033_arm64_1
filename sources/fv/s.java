package fv;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class s {

    /* renamed from: d, reason: collision with root package name */
    public static final s f233750d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ s[] f233751e;

    static {
        s sVar = new s("First", 0);
        f233750d = sVar;
        s[] sVarArr = {sVar, new s("All", 1)};
        f233751e = sVarArr;
        wh5.b.a(sVarArr);
    }

    public s(String str, int i16) {
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f233751e.clone();
    }
}
