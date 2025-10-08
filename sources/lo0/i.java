package lo0;

/* loaded from: classes7.dex */
public final class i extends Enum {

    /* renamed from: d */
    public static final i f298885d;

    /* renamed from: e */
    public static final i f298886e;

    /* renamed from: f */
    public static final i f298887f;

    /* renamed from: g */
    public static final i f298888g;

    /* renamed from: h */
    public static final i f298889h;

    /* renamed from: i */
    public static final /* synthetic */ i[] f298890i;

    static {
        i iVar = new i("INITIALIZING", 0);
        f298885d = iVar;
        i iVar2 = new i("LOADING", 1);
        f298886e = iVar2;
        i iVar3 = new i("LOADED", 2);
        f298887f = iVar3;
        i iVar4 = new i("FAILED", 3);
        f298888g = iVar4;
        i iVar5 = new i("DISABLED", 4);
        f298889h = iVar5;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5};
        f298890i = iVarArr;
        wh5.b.a(iVarArr);
    }

    public i(String str, int i16) {
        super(str, i16);
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f298890i.clone();
    }
}
