package hb3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f260461d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f260462e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f260463f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ c[] f260464g;

    static {
        c cVar = new c("Gallery", 0);
        f260461d = cVar;
        c cVar2 = new c("Select", 1);
        f260462e = cVar2;
        c cVar3 = new c("CheckBox", 2);
        f260463f = cVar3;
        c[] cVarArr = {cVar, cVar2, cVar3};
        f260464g = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f260464g.clone();
    }
}
