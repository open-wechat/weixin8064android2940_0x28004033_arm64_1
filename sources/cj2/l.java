package cj2;

import com.tencent.mm.plugin.finder.extension.reddot.j9;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;

/* loaded from: classes2.dex */
public final class l implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderStreamTabPreloadCore f24121d;

    public l(FinderStreamTabPreloadCore finderStreamTabPreloadCore) {
        this.f24121d = finderStreamTabPreloadCore;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws Throwable {
        ra raVar;
        j9 j9Var = (j9) obj;
        if (j9Var.f99557a && (raVar = j9Var.f99559c) != null) {
            this.f24121d.J3(raVar, true);
        }
    }
}
