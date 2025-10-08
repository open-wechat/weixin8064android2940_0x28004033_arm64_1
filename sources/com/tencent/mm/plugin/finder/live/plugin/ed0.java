package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class ed0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ld0 f106501d;

    public ed0(ld0 ld0Var) {
        this.f106501d = ld0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        com.tencent.mm.plugin.finder.live.widget.qi qiVar;
        ci ciVar = (ci) this.f106501d.W0(ci.class);
        if (ciVar == null || (qiVar = ciVar.f106240p) == null) {
            return;
        }
        qiVar.g();
    }
}
