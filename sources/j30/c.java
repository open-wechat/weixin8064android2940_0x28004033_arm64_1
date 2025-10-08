package j30;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f276499d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f276500e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c[] f276501f;

    static {
        c cVar = new c("Success", 0);
        f276499d = cVar;
        c cVar2 = new c("Error", 1);
        f276500e = cVar2;
        c[] cVarArr = {cVar, cVar2};
        f276501f = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f276501f.clone();
    }
}
