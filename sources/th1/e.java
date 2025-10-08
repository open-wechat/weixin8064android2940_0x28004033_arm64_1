package th1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f364443d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f364444e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f364445f;

    /* renamed from: g, reason: collision with root package name */
    public static final e f364446g;

    /* renamed from: h, reason: collision with root package name */
    public static final e f364447h;

    /* renamed from: i, reason: collision with root package name */
    public static final e f364448i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ e[] f364449m;

    static {
        e eVar = new e("OnPageEnter", 0);
        f364443d = eVar;
        e eVar2 = new e("OnGetDataComplete", 1);
        f364444e = eVar2;
        e eVar3 = new e("OnSortFilterClicked", 2);
        f364445f = eVar3;
        e eVar4 = new e("OnCompleteBtnClicked", 3);
        f364446g = eVar4;
        e eVar5 = new e("OnSearchClicked", 4);
        f364447h = eVar5;
        e eVar6 = new e("OnMoreIconClicked", 5);
        f364448i = eVar6;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5, eVar6};
        f364449m = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f364449m.clone();
    }
}
