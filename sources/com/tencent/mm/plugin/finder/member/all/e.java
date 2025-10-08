package com.tencent.mm.plugin.finder.member.all;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.MMActivity;
import j42.w;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class e implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f114149d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f114150e;

    public e(BaseFinderFeed baseFinderFeed, m mVar) {
        this.f114149d = baseFinderFeed;
        this.f114150e = mVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            m mVar = this.f114150e;
            MMActivity mMActivity = mVar.f114163d;
            BaseFinderFeed baseFinderFeed = this.f114149d;
            if (!w.j(baseFinderFeed, mMActivity)) {
                g4Var.a(2, R.string.f46365tr);
            }
            MMActivity mMActivity2 = mVar.f114163d;
            String strE = np2.c.e(mMActivity2);
            String str = mVar.f114164e;
            if ((kotlin.jvm.internal.o.b(str, strE) && baseFinderFeed.getFeedObject().isQAFeed()) || w.j(baseFinderFeed, mMActivity2)) {
                g4Var.a(1, R.string.f46338t0);
            }
            if (!w.j(baseFinderFeed, mMActivity2) && baseFinderFeed.getFeedObject().isQAFeed() && kotlin.jvm.internal.o.b(str, np2.c.e(mMActivity2))) {
                g4Var.a(4, R.string.mqk);
            }
            String str2 = z.f182616a;
            if (vs4.c.a()) {
                g4Var.a(3, R.string.f46335sx);
            }
        }
    }
}
