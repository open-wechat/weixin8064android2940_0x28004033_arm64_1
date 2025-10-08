package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class go extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final go f119729d = new go();

    public go() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(172800, "\u8f6c\u53d1\u6309\u94ae\u53ef\u51fa\u83dc\u5355\u6559\u80b2\u9650\u5236\u7684\u65f6\u95f4\u95f4\u9694", null);
        aVar.a("FINDER_SHARE_TO_MORE_SHOW_GUIDE_INTERVAL", ph5.c0.i(172800, 5, 10), ph5.c0.i("default:2day", "5s", "10s"));
        return aVar;
    }
}
