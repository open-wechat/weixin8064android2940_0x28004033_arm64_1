package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.ui.MMActivity;
import java.util.List;
import wq4.xm2;

/* loaded from: classes2.dex */
public final class ok extends com.tencent.mm.plugin.finder.convert.ag {
    public final /* synthetic */ zk Y;
    public final /* synthetic */ ShareRelPresenter$buildItemCoverts$1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok(zk zkVar, ShareRelPresenter$buildItemCoverts$1 shareRelPresenter$buildItemCoverts$1, xm2.j7 j7Var, boolean z16, int i16) {
        super(j7Var, zkVar, z16, i16, false, 16, null);
        this.Y = zkVar;
        this.Z = shareRelPresenter$buildItemCoverts$1;
    }

    @Override // com.tencent.mm.plugin.finder.convert.ag, c75.r
    /* renamed from: H1 */
    public void h(c75.s0 holder, sf2.r1 item, int i16, int i17, boolean z16, List list) throws Exception {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        zk zkVar = this.Y;
        if (zkVar.U) {
            c52.r.f19660a.a(holder);
        }
        ShareRelPresenter$buildItemCoverts$1 shareRelPresenter$buildItemCoverts$1 = this.Z;
        shareRelPresenter$buildItemCoverts$1.addListener(holder, i16);
        xm2 xm2Var = zkVar.R;
        if (xm2Var != null) {
            shareRelPresenter$buildItemCoverts$1.refreshThankForwardButton(holder, item, xm2Var);
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void h0(c75.s0 holder, BaseFinderFeed baseFinderFeed, View it, int i16) {
        sf2.r1 item = (sf2.r1) baseFinderFeed;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(it, "it");
        super.h0(holder, item, it, i16);
        MMActivity activity = this.Y.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        sk2.b0 b0Var = (sk2.b0) d05.z.f207384a.a(activity).e(sk2.b0.class);
        if (b0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j(b0Var.f356939r, "[forbidToShow]", null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void w0(c75.s0 holder, BaseFinderFeed baseFinderFeed, boolean z16, long j16, ld0 ld0Var, int i16, int i17, boolean z17, long j17, int i18, int i19) {
        sf2.r1 item = (sf2.r1) baseFinderFeed;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.w0(holder, item, z16, j16, ld0Var, i16, i17, z17, j17, i18, i19);
        MMActivity activity = this.Y.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        sk2.b0 b0Var = (sk2.b0) d05.z.f207384a.a(activity).e(sk2.b0.class);
        if (b0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j(b0Var.f356939r, "[forbidToShow]", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0023  */
    @Override // com.tencent.mm.plugin.finder.convert.od
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean x(int r5) {
        /*
            r4 = this;
            com.tencent.mm.plugin.finder.ui.zk r0 = r4.Y
            wq4.xm2 r0 = r0.R
            r1 = 0
            if (r0 == 0) goto Lc
            java.lang.String r0 = r0.getString(r1)
            goto Ld
        Lc:
            r0 = 0
        Ld:
            java.lang.String r2 = nt0.w1.s()
            r3 = 1
            if (r5 != 0) goto L2d
            if (r0 == 0) goto L23
            int r5 = r0.length()
            if (r5 <= 0) goto L1e
            r5 = r3
            goto L1f
        L1e:
            r5 = r1
        L1f:
            if (r5 != r3) goto L23
            r5 = r3
            goto L24
        L23:
            r5 = r1
        L24:
            if (r5 == 0) goto L2d
            boolean r5 = r0.equals(r2)
            if (r5 != 0) goto L2d
            r1 = r3
        L2d:
            r5 = r1 ^ 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.ok.x(int):boolean");
    }
}
