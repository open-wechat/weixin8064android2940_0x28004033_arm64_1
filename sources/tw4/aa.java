package tw4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class aa {

    /* renamed from: d, reason: collision with root package name */
    public static final aa f367571d;

    /* renamed from: e, reason: collision with root package name */
    public static final aa f367572e;

    /* renamed from: f, reason: collision with root package name */
    public static final aa f367573f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ aa[] f367574g;

    static {
        aa aaVar = new aa("MEDIUM", 0);
        f367571d = aaVar;
        aa aaVar2 = new aa("SMALL", 1);
        f367572e = aaVar2;
        aa aaVar3 = new aa("MINI", 2);
        f367573f = aaVar3;
        aa[] aaVarArr = {aaVar, aaVar2, aaVar3};
        f367574g = aaVarArr;
        wh5.b.a(aaVarArr);
    }

    public aa(String str, int i16) {
    }

    public static aa valueOf(String str) {
        return (aa) Enum.valueOf(aa.class, str);
    }

    public static aa[] values() {
        return (aa[]) f367574g.clone();
    }
}
