package qn2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f338178d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f338179e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c[] f338180f;

    static {
        c cVar = new c("IgnoreNew", 0);
        f338178d = cVar;
        c cVar2 = new c("CancelOld", 1);
        f338179e = cVar2;
        c[] cVarArr = {cVar, cVar2};
        f338180f = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f338180f.clone();
    }
}
