package com.tencent.mm.ui.chatting.component;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class nj {

    /* renamed from: d, reason: collision with root package name */
    public static final nj f187856d;

    /* renamed from: e, reason: collision with root package name */
    public static final nj f187857e;

    /* renamed from: f, reason: collision with root package name */
    public static final nj f187858f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ nj[] f187859g;

    static {
        nj njVar = new nj("BarStatusEmpty", 0);
        f187856d = njVar;
        nj njVar2 = new nj("BarStatusTranslating", 1);
        f187857e = njVar2;
        nj njVar3 = new nj("BarStatusTranslateFinish", 2);
        f187858f = njVar3;
        nj[] njVarArr = {njVar, njVar2, njVar3};
        f187859g = njVarArr;
        wh5.b.a(njVarArr);
    }

    public nj(String str, int i16) {
    }

    public static nj valueOf(String str) {
        return (nj) Enum.valueOf(nj.class, str);
    }

    public static nj[] values() {
        return (nj[]) f187859g.clone();
    }
}
