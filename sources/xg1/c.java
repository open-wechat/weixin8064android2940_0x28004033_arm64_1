package xg1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f423377d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f423378e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f423379f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f423380g;

    /* renamed from: h, reason: collision with root package name */
    public static final c f423381h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ c[] f423382i;

    static {
        c cVar = new c("DEVICE_NOT_FOUND", 0);
        f423377d = cVar;
        c cVar2 = new c("UUID_NOT_MATCH", 1);
        f423378e = cVar2;
        c cVar3 = new c("DEVICE_ID_NOT_MATCH", 2);
        f423379f = cVar3;
        c cVar4 = new c("REGENERATE_DEVICE_ID_FAIL", 3);
        f423380g = cVar4;
        c cVar5 = new c("PATH_CORRUPTED", 4);
        f423381h = cVar5;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5};
        f423382i = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f423382i.clone();
    }
}
