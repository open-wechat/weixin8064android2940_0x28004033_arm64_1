package ik3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f270582d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f270583e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c[] f270584f;

    static {
        c cVar = new c("FREE", 0);
        f270582d = cVar;
        c cVar2 = new c("CENTER", 1);
        f270583e = cVar2;
        c[] cVarArr = {cVar, cVar2};
        f270584f = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f270584f.clone();
    }
}
