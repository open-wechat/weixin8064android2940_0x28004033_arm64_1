package com.tencent.mm.plugin.finder.member.question;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.z;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class h implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f114402d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f114403e;

    public h(s sVar, BaseFinderFeed baseFinderFeed) {
        this.f114402d = sVar;
        this.f114403e = baseFinderFeed;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            s sVar = this.f114402d;
            boolean zF = sVar.f();
            BaseFinderFeed baseFinderFeed = this.f114403e;
            if (zF) {
                if (baseFinderFeed.getFeedObject().getStickyTime() == 0) {
                    g4Var.a(4, R.string.f8k);
                } else {
                    g4Var.a(5, R.string.lsu);
                }
            }
            if (sVar.f() || j42.w.j(baseFinderFeed, sVar.f114420d)) {
                g4Var.a(1, R.string.f46338t0);
            }
            if (!j42.w.j(baseFinderFeed, sVar.f114420d)) {
                g4Var.a(2, R.string.f46365tr);
            }
            if (!j42.w.j(baseFinderFeed, sVar.f114420d) && baseFinderFeed.getFeedObject().isQAFeed() && sVar.f()) {
                g4Var.a(6, R.string.mqk);
            }
            String str = z.f182616a;
            if (vs4.c.a()) {
                g4Var.a(3, R.string.f46335sx);
            }
        }
    }
}
