package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class lr extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final lr f119997d = new lr();

    public lr() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(400, "feed\u957f\u6309\u51fa\u83dc\u5355\u65f6\u95f4(ms)", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_long_click_menu_time, false, 2, null);
        aVar.a("FINDER_TIMELINE_LONG_PRESS_TIMEOUT", ph5.c0.i(400, 450, 500, Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.contact.n0.CTRL_INDEX), 600, Integer.valueOf(a71.c.CTRL_INDEX), 700, 750, 800), ph5.c0.i("400(\u9ed8\u8ba4)", "450", "500", "550", "600", "650", "700", "750", "800"));
        return aVar;
    }
}
