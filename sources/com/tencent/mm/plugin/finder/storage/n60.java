package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class n60 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final n60 f120083d = new n60();

    public n60() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(20, "\u53d1\u8868\u77ed\u6807\u9898\u5b57\u6570\u9650\u5236", null);
        aVar.b("FinderMediaShortTextLimit");
        aVar.a("FINDER_POST_SHORT_TITLE_LIMIT", ph5.b0.c(10), ph5.b0.c("\u5b57\u6570\u9650\u523610"));
        return aVar;
    }
}
