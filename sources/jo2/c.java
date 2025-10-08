package jo2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f281621d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ c[] f281622e;

    static {
        c cVar = new c("LEFT_TO_RIGHT", 0);
        c cVar2 = new c("RIGHT_TO_LEFT", 1);
        f281621d = cVar2;
        c[] cVarArr = {cVar, cVar2, new c("TOP_TO_BOTTOM", 2), new c("BOTTOM_TO_TOP", 3)};
        f281622e = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f281622e.clone();
    }
}
