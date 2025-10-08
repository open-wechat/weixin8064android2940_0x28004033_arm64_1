package xo0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f425693d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f425694e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c[] f425695f;

    static {
        c cVar = new c("ADD", 0);
        f425693d = cVar;
        c cVar2 = new c("EDIT", 1);
        f425694e = cVar2;
        c[] cVarArr = {cVar, cVar2};
        f425695f = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f425695f.clone();
    }
}
