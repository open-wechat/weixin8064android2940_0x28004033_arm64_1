package jq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f282035d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f282036e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c[] f282037f;

    static {
        c cVar = new c("Interacting", 0);
        f282035d = cVar;
        c cVar2 = new c("Idle", 1);
        f282036e = cVar2;
        c[] cVarArr = {cVar, cVar2};
        f282037f = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f282037f.clone();
    }
}
