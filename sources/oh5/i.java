package oh5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final i f319903d;

    /* renamed from: e, reason: collision with root package name */
    public static final i f319904e;

    /* renamed from: f, reason: collision with root package name */
    public static final i f319905f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ i[] f319906g;

    static {
        i iVar = new i("SYNCHRONIZED", 0);
        f319903d = iVar;
        i iVar2 = new i("PUBLICATION", 1);
        f319904e = iVar2;
        i iVar3 = new i("NONE", 2);
        f319905f = iVar3;
        i[] iVarArr = {iVar, iVar2, iVar3};
        f319906g = iVarArr;
        wh5.b.a(iVarArr);
    }

    public i(String str, int i16) {
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f319906g.clone();
    }
}
