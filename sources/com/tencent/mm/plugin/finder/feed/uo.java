package com.tencent.mm.plugin.finder.feed;

import android.app.Activity;
import com.tencent.mm.R;
import wq4.ns0;
import wq4.w92;

/* loaded from: classes2.dex */
public final class uo implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f104985d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gp f104986e;

    public uo(Activity activity, gp gpVar) {
        this.f104985d = activity;
        this.f104986e = gpVar;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        w92 req = (w92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        Activity activity = this.f104985d;
        if (integer == 0) {
            tw4.u7.makeText(activity, R.string.cwh, 0).show();
            return;
        }
        tw4.u7.makeText(activity, R.string.cwg, 0).show();
        com.tencent.mm.sdk.platformtools.m2.j(this.f104986e.f100974r, "finder_feed_open_comment_no_ok " + ret.getInteger(1), null);
    }
}
