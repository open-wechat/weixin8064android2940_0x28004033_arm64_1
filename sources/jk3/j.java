package jk3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final j f280647d;

    /* renamed from: e, reason: collision with root package name */
    public static final j f280648e;

    /* renamed from: f, reason: collision with root package name */
    public static final j f280649f;

    /* renamed from: g, reason: collision with root package name */
    public static final j f280650g;

    /* renamed from: h, reason: collision with root package name */
    public static final j f280651h;

    /* renamed from: i, reason: collision with root package name */
    public static final j f280652i;

    /* renamed from: m, reason: collision with root package name */
    public static final j f280653m;

    /* renamed from: n, reason: collision with root package name */
    public static final j f280654n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ j[] f280655o;

    static {
        j jVar = new j("EditItemTypeDefault", 0);
        j jVar2 = new j("EditItemTypeText", 1);
        f280647d = jVar2;
        j jVar3 = new j("EditItemTypeTip", 2);
        f280648e = jVar3;
        j jVar4 = new j("EditItemTypePosition", 3);
        f280649f = jVar4;
        j jVar5 = new j("EditItemTypeLyrics", 4);
        f280650g = jVar5;
        j jVar6 = new j("EditItemTypeEmoji", 5);
        f280651h = jVar6;
        j jVar7 = new j("EditItemTypeCaption", 6);
        f280652i = jVar7;
        j jVar8 = new j("EditItemTypeRecordCaption", 7);
        f280653m = jVar8;
        j jVar9 = new j("EditItemTypePagSticker", 8);
        f280654n = jVar9;
        j[] jVarArr = {jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9};
        f280655o = jVarArr;
        wh5.b.a(jVarArr);
    }

    public j(String str, int i16) {
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f280655o.clone();
    }
}
