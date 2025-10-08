package com.tencent.mm.plugin.finder.storage;

import android.app.Activity;

/* loaded from: classes.dex */
public final class d6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final d6 f119519d = new d6();

    public d6() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Activity activity = (Activity) obj;
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_SURVEY_INFO_STRING_SYNC, "{}");
        if (activity != null) {
            tw4.u7.makeText(activity, "\u5df2\u6e05\u9664\u7528\u6237\u95ee\u5377\u51fa\u73b0\u6b21\u6570", 0).show();
        }
        return oh5.f0.f319900a;
    }
}
