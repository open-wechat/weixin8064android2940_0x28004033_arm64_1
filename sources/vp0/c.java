package vp0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f385292d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f385293e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c[] f385294f;

    static {
        c cVar = new c("EMOTION", 0);
        f385292d = cVar;
        c cVar2 = new c("TIME_AND_PLACE", 1);
        f385293e = cVar2;
        c[] cVarArr = {cVar, cVar2};
        f385294f = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f385294f.clone();
    }
}
