package i30;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f266533d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f266534e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f266535f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f266536g;

    /* renamed from: h, reason: collision with root package name */
    public static final c f266537h;

    /* renamed from: i, reason: collision with root package name */
    public static final c f266538i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ c[] f266539m;

    static {
        c cVar = new c("Success", 0);
        f266533d = cVar;
        c cVar2 = new c("Cancel", 1);
        c cVar3 = new c("ParamsError", 2);
        f266534e = cVar3;
        c cVar4 = new c("PreBuildError", 3);
        f266535f = cVar4;
        c cVar5 = new c("CopyInputFileError", 4);
        f266536g = cVar5;
        c cVar6 = new c("ChangeInputWxamToJpgError", 5);
        f266537h = cVar6;
        c cVar7 = new c("ThumbFileError", 6);
        f266538i = cVar7;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7};
        f266539m = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f266539m.clone();
    }
}
