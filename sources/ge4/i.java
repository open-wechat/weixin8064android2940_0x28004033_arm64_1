package ge4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final i f237842d;

    /* renamed from: e, reason: collision with root package name */
    public static final i f237843e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ i[] f237844f;

    static {
        i iVar = new i("continuousSubscription", 0);
        f237842d = iVar;
        i iVar2 = new i("singleSubscription", 1);
        f237843e = iVar2;
        i[] iVarArr = {iVar, iVar2};
        f237844f = iVarArr;
        wh5.b.a(iVarArr);
    }

    public i(String str, int i16) {
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f237844f.clone();
    }
}
