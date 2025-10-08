package e30;

/* loaded from: classes7.dex */
public final class c extends Enum {

    /* renamed from: d */
    public static final c f218103d;

    /* renamed from: e */
    public static final c f218104e;

    /* renamed from: f */
    public static final /* synthetic */ c[] f218105f;

    static {
        c cVar = new c("Start", 0);
        f218103d = cVar;
        c cVar2 = new c("AlreadyStart", 1);
        c cVar3 = new c("Finish", 2);
        f218104e = cVar3;
        c[] cVarArr = {cVar, cVar2, cVar3};
        f218105f = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
        super(str, i16);
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f218105f.clone();
    }
}
