package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public enum qd {
    APP_LAUNCH("appLaunch"),
    NAVIGATE_TO(j61.r.NAME),
    NAVIGATE_BACK(j61.p.NAME),
    REDIRECT_TO(j61.l0.NAME),
    REWRITE_ROUTE(j61.n0.NAME),
    RE_LAUNCH("reLaunch"),
    AUTO_RE_LAUNCH("autoReLaunch"),
    SWITCH_TAB(j61.g2.NAME),
    DISMISS_PIP("dismissPip"),
    /* JADX INFO: Fake field, exist only in values array */
    RELOAD("reload");


    /* renamed from: d, reason: collision with root package name */
    public final String f81953d;

    qd(String str) {
        this.f81953d = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f81953d;
    }
}
