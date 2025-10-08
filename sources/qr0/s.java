package qr0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class s {

    /* renamed from: d, reason: collision with root package name */
    public static final s f339234d;

    /* renamed from: e, reason: collision with root package name */
    public static final s f339235e;

    /* renamed from: f, reason: collision with root package name */
    public static final s f339236f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ s[] f339237g;

    static {
        s sVar = new s("PLAYER_TIME_CHANGED", 0);
        f339234d = sVar;
        s sVar2 = new s("DRAGGING_AUTO_SCROLLING", 1);
        s sVar3 = new s("DRAGGING", 2);
        f339235e = sVar3;
        s sVar4 = new s("UP", 3);
        f339236f = sVar4;
        s[] sVarArr = {sVar, sVar2, sVar3, sVar4};
        f339237g = sVarArr;
        wh5.b.a(sVarArr);
    }

    public s(String str, int i16) {
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f339237g.clone();
    }
}
