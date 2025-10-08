package com.tencent.mm.plugin.finder.convert;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class gr {

    /* renamed from: d, reason: collision with root package name */
    public static final gr f97895d;

    /* renamed from: e, reason: collision with root package name */
    public static final gr f97896e;

    /* renamed from: f, reason: collision with root package name */
    public static final gr f97897f;

    /* renamed from: g, reason: collision with root package name */
    public static final gr f97898g;

    /* renamed from: h, reason: collision with root package name */
    public static final gr f97899h;

    /* renamed from: i, reason: collision with root package name */
    public static final gr f97900i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ gr[] f97901m;

    static {
        gr grVar = new gr("FOLLOW", 0);
        f97895d = grVar;
        gr grVar2 = new gr("FRIEND", 1);
        f97896e = grVar2;
        gr grVar3 = new gr("ORIGIN", 2);
        f97897f = grVar3;
        gr grVar4 = new gr("TEMPLATE", 3);
        f97898g = grVar4;
        gr grVar5 = new gr("MOST_FOLLOW_TMPL_PAGE", 4);
        f97899h = grVar5;
        gr grVar6 = new gr("FIRST_PUBLISH_TMP_PAGE", 5);
        f97900i = grVar6;
        gr[] grVarArr = {grVar, grVar2, grVar3, grVar4, grVar5, grVar6};
        f97901m = grVarArr;
        wh5.b.a(grVarArr);
    }

    public gr(String str, int i16) {
    }

    public static gr valueOf(String str) {
        return (gr) Enum.valueOf(gr.class, str);
    }

    public static gr[] values() {
        return (gr[]) f97901m.clone();
    }
}
