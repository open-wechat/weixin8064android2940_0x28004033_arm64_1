package ki3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f289970d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f289971e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c[] f289972f;

    static {
        c cVar = new c("FLASH_ON", 0);
        f289970d = cVar;
        c cVar2 = new c("FLASH_OFF", 1);
        f289971e = cVar2;
        c[] cVarArr = {cVar, cVar2};
        f289972f = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f289972f.clone();
    }
}
