package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import wq4.ns0;
import wq4.w92;

/* loaded from: classes.dex */
public final class w00 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f128143d;

    public w00(MMActivity mMActivity) {
        this.f128143d = mMActivity;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        w92 req = (w92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        MMActivity mMActivity = this.f128143d;
        if (integer == 0) {
            tw4.u7.makeText(mMActivity, R.string.cwh, 0).show();
            return;
        }
        tw4.u7.makeText(mMActivity, R.string.cwg, 0).show();
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "finder_feed_open_comment_no_ok " + ret.getInteger(1), null);
    }
}
