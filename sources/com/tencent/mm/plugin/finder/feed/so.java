package com.tencent.mm.plugin.finder.feed;

import android.app.Activity;
import com.tencent.mm.R;
import wq4.ns0;
import wq4.oa2;

/* loaded from: classes2.dex */
public final class so extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f103168d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so(Activity activity) {
        super(2);
        this.f103168d = activity;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        oa2 req = (oa2) obj;
        ns0 ret = (ns0) obj2;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        Activity activity = this.f103168d;
        tw4.u7.f(activity, activity.getString(R.string.f47943f62), ro.f103080a);
        dl2.t.f214868a.m(ph5.p0.f327427d, 2, "", true);
        return oh5.f0.f319900a;
    }
}
