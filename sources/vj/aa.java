package vj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class aa {

    /* renamed from: e, reason: collision with root package name */
    public static final aa f382942e;

    /* renamed from: f, reason: collision with root package name */
    public static final aa f382943f;

    /* renamed from: g, reason: collision with root package name */
    public static final aa f382944g;

    /* renamed from: h, reason: collision with root package name */
    public static final aa f382945h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ aa[] f382946i;

    /* renamed from: d, reason: collision with root package name */
    public final int f382947d;

    static {
        aa aaVar = new aa("Body", 0, 0);
        f382942e = aaVar;
        aa aaVar2 = new aa("Button_Pause", 1, 1);
        f382943f = aaVar2;
        aa aaVar3 = new aa("Button_Close", 2, 2);
        f382944g = aaVar3;
        aa aaVar4 = new aa("Button_Play", 3, 3);
        f382945h = aaVar4;
        aa[] aaVarArr = {aaVar, aaVar2, aaVar3, aaVar4};
        f382946i = aaVarArr;
        wh5.b.a(aaVarArr);
    }

    public aa(String str, int i16, int i17) {
        this.f382947d = i17;
    }

    public static aa valueOf(String str) {
        return (aa) Enum.valueOf(aa.class, str);
    }

    public static aa[] values() {
        return (aa[]) f382946i.clone();
    }
}
