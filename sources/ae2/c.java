package ae2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f2587d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f2588e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f2589f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ c[] f2590g;

    static {
        c cVar = new c("Success", 0);
        f2587d = cVar;
        c cVar2 = new c("Acc_Download_Failed", 1);
        f2588e = cVar2;
        c cVar3 = new c("Acc_Parse_Failed", 2);
        f2589f = cVar3;
        c[] cVarArr = {cVar, cVar2, cVar3};
        f2590g = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f2590g.clone();
    }
}
