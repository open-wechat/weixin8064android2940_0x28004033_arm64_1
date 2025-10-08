package com.tencent.mm.plugin.finder.live.widget;

import android.os.Bundle;
import android.text.TextUtils;
import wq4.ok1;

/* loaded from: classes3.dex */
public final class r10 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ok1 f112981d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k20 f112982e;

    public r10(ok1 ok1Var, k20 k20Var) {
        this.f112981d = ok1Var;
        this.f112982e = k20Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_IS_ENTERING_COMMENT", true);
        ok1 ok1Var = this.f112981d;
        if (!TextUtils.isEmpty(ok1Var != null ? ok1Var.getString(6) : null)) {
            bundle.putString("PARAM_FINDER_LIVE_AUTO_INPUT_MSG", ok1Var != null ? ok1Var.getString(6) : null);
            StringBuilder sb6 = new StringBuilder("[input-auto-wording]  text = ");
            sb6.append(ok1Var != null ? ok1Var.getString(6) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", sb6.toString(), null);
        }
        bundle.putBoolean("PARAM_FINDER_LIVE_NEED_NOTIFY_SEND_MSG_RESULT", true);
        long jCurrentTimeMillis = System.currentTimeMillis();
        k20 k20Var = this.f112982e;
        k20Var.f112285x = jCurrentTimeMillis;
        bundle.putLong("PARAM_FINDER_LIVE_SEND_MSG_SESSION_ID", k20Var.f112285x);
        k20Var.f112263b.statusChange(aj0.b.X, bundle);
    }
}
