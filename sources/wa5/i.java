package wa5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final i f390241d;

    /* renamed from: e, reason: collision with root package name */
    public static final i f390242e;

    /* renamed from: f, reason: collision with root package name */
    public static final i f390243f;

    /* renamed from: g, reason: collision with root package name */
    public static final i f390244g;

    /* renamed from: h, reason: collision with root package name */
    public static final i f390245h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ i[] f390246i;

    static {
        i iVar = new i("Verbose", 0);
        f390241d = iVar;
        i iVar2 = new i("Debug", 1);
        f390242e = iVar2;
        i iVar3 = new i("Info", 2);
        f390243f = iVar3;
        i iVar4 = new i("Warn", 3);
        f390244g = iVar4;
        i iVar5 = new i("Error", 4);
        f390245h = iVar5;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5, new i("Assert", 5)};
        f390246i = iVarArr;
        wh5.b.a(iVarArr);
    }

    public i(String str, int i16) {
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f390246i.clone();
    }
}
