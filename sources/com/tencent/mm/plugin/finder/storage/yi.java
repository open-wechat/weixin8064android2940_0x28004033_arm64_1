package com.tencent.mm.plugin.finder.storage;

import android.app.Activity;

/* loaded from: classes2.dex */
public final class yi extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final yi f120710d = new yi();

    public yi() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Activity activity = (Activity) obj;
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_POST_ORIGIN_GREEN_TIPS_SHOW_COUNT_INT_SYNC, 0);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_POST_ORIGIN_GREEN_TIPS_LAST_CONFIG_STRING_SYNC, "");
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_POST_ORIGIN_GREEN_TIPS_SHOW_MULTI_TIMESTAMP_STRING_SYNC, "");
        if (activity != null) {
            tw4.u7.makeText(activity, "\u5df2\u6e05\u9664\uff0c\u53ef\u91cd\u65b0\u6d4b\u8bd5", 0).show();
        }
        return oh5.f0.f319900a;
    }
}
