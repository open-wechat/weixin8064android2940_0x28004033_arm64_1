package com.tencent.mm.plugin.finder.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ne {

    /* renamed from: d, reason: collision with root package name */
    public static final ne f124674d;

    /* renamed from: e, reason: collision with root package name */
    public static final ne f124675e;

    /* renamed from: f, reason: collision with root package name */
    public static final ne f124676f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ ne[] f124677g;

    static {
        ne neVar = new ne("Invalid", 0);
        f124674d = neVar;
        ne neVar2 = new ne("Card", 1);
        f124675e = neVar2;
        ne neVar3 = new ne("Bubble", 2);
        f124676f = neVar3;
        ne[] neVarArr = {neVar, neVar2, neVar3};
        f124677g = neVarArr;
        wh5.b.a(neVarArr);
    }

    public ne(String str, int i16) {
    }

    public static ne valueOf(String str) {
        return (ne) Enum.valueOf(ne.class, str);
    }

    public static ne[] values() {
        return (ne[]) f124677g.clone();
    }
}
