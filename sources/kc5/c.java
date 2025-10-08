package kc5;

/* loaded from: classes12.dex */
public final class c extends Enum {

    /* renamed from: d */
    public static final c f288407d;

    /* renamed from: e */
    public static final c f288408e;

    /* renamed from: f */
    public static final c f288409f;

    /* renamed from: g */
    public static final c f288410g;

    /* renamed from: h */
    public static final /* synthetic */ c[] f288411h;

    static {
        c cVar = new c("DETECT_MODEL", 0);
        f288407d = cVar;
        c cVar2 = new c("SR_MODEL", 1);
        f288408e = cVar2;
        c cVar3 = new c("SEGMENTATION_MODEL", 2);
        f288409f = cVar3;
        c cVar4 = new c("REVERSE_CLS", 3);
        f288410g = cVar4;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4};
        f288411h = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
        super(str, i16);
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f288411h.clone();
    }
}
