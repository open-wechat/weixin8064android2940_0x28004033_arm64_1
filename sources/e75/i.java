package e75;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final i f219598d;

    /* renamed from: e, reason: collision with root package name */
    public static final i f219599e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ i[] f219600f;

    static {
        i iVar = new i("RANGE", 0);
        f219598d = iVar;
        i iVar2 = new i("PATH", 1);
        f219599e = iVar2;
        i[] iVarArr = {iVar, iVar2};
        f219600f = iVarArr;
        wh5.b.a(iVarArr);
    }

    public i(String str, int i16) {
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f219600f.clone();
    }
}
