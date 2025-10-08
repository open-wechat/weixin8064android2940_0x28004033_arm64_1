package com.tencent.mm.mj_publisher.finder.movie_composing.panel.base;

/* loaded from: classes6.dex */
public final class p extends Enum {

    /* renamed from: d */
    public static final p f65160d;

    /* renamed from: e */
    public static final p f65161e;

    /* renamed from: f */
    public static final p f65162f;

    /* renamed from: g */
    public static final p f65163g;

    /* renamed from: h */
    public static final p f65164h;

    /* renamed from: i */
    public static final p f65165i;

    /* renamed from: m */
    public static final p f65166m;

    /* renamed from: n */
    public static final p f65167n;

    /* renamed from: o */
    public static final p f65168o;

    /* renamed from: p */
    public static final /* synthetic */ p[] f65169p;

    static {
        p pVar = new p("INITIALIZING", 0);
        f65160d = pVar;
        p pVar2 = new p("ATTACH", 1);
        f65161e = pVar2;
        p pVar3 = new p("ATTACHED", 2);
        f65162f = pVar3;
        p pVar4 = new p("OPEN", 3);
        f65163g = pVar4;
        p pVar5 = new p("OPENED", 4);
        f65164h = pVar5;
        p pVar6 = new p("CLOSE", 5);
        f65165i = pVar6;
        p pVar7 = new p("CLOSED", 6);
        f65166m = pVar7;
        p pVar8 = new p("DETACH", 7);
        f65167n = pVar8;
        p pVar9 = new p("DETACHED", 8);
        f65168o = pVar9;
        p[] pVarArr = {pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, pVar8, pVar9};
        f65169p = pVarArr;
        wh5.b.a(pVarArr);
    }

    public p(String str, int i16) {
        super(str, i16);
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f65169p.clone();
    }
}
