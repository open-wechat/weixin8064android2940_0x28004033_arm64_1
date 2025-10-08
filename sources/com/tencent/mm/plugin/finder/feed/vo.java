package com.tencent.mm.plugin.finder.feed;

import android.app.Activity;
import com.tencent.mm.R;
import wq4.ns0;
import wq4.w92;

/* loaded from: classes2.dex */
public final class vo implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f105060d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gp f105061e;

    public vo(Activity activity, gp gpVar) {
        this.f105060d = activity;
        this.f105061e = gpVar;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        w92 req = (w92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        Activity activity = this.f105060d;
        if (integer == 0) {
            tw4.u7.makeText(activity, R.string.cv6, 0).show();
            return;
        }
        tw4.u7.makeText(activity, R.string.cv5, 0).show();
        com.tencent.mm.sdk.platformtools.m2.j(this.f105061e.f100974r, "finder_feed_close_comment_ok " + ret.getInteger(1), null);
    }
}
