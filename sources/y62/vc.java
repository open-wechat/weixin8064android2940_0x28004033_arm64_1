package y62;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class vc {

    /* renamed from: d, reason: collision with root package name */
    public static final vc f431975d;

    /* renamed from: e, reason: collision with root package name */
    public static final vc f431976e;

    /* renamed from: f, reason: collision with root package name */
    public static final vc f431977f;

    /* renamed from: g, reason: collision with root package name */
    public static final vc f431978g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ vc[] f431979h;

    static {
        vc vcVar = new vc("Invalid", 0);
        f431975d = vcVar;
        vc vcVar2 = new vc("Anchor", 1);
        f431976e = vcVar2;
        vc vcVar3 = new vc("Manager", 2);
        f431977f = vcVar3;
        vc vcVar4 = new vc("Visitor", 3);
        f431978g = vcVar4;
        vc[] vcVarArr = {vcVar, vcVar2, vcVar3, vcVar4};
        f431979h = vcVarArr;
        wh5.b.a(vcVarArr);
    }

    public vc(String str, int i16) {
    }

    public static vc valueOf(String str) {
        return (vc) Enum.valueOf(vc.class, str);
    }

    public static vc[] values() {
        return (vc[]) f431979h.clone();
    }
}
