package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.ui.MMActivity;
import java.util.List;

/* loaded from: classes2.dex */
public final class pk extends com.tencent.mm.plugin.finder.convert.ee {
    public final /* synthetic */ zk Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk(zk zkVar, boolean z16, int i16) {
        super(zkVar, z16, i16, false, 8, null);
        this.Z = zkVar;
    }

    @Override // com.tencent.mm.plugin.finder.convert.ee, c75.r
    /* renamed from: I1 */
    public void h(c75.s0 holder, sf2.c1 item, int i16, int i17, boolean z16, List list) throws Exception {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        if (this.Z.U) {
            c52.r.f19660a.a(holder);
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void h0(c75.s0 holder, BaseFinderFeed baseFinderFeed, View it, int i16) {
        sf2.c1 item = (sf2.c1) baseFinderFeed;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(it, "it");
        super.h0(holder, item, it, i16);
        MMActivity activity = this.Z.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        sk2.b0 b0Var = (sk2.b0) d05.z.f207384a.a(activity).e(sk2.b0.class);
        if (b0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j(b0Var.f356939r, "[forbidToShow]", null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void w0(c75.s0 holder, BaseFinderFeed baseFinderFeed, boolean z16, long j16, ld0 ld0Var, int i16, int i17, boolean z17, long j17, int i18, int i19) {
        sf2.c1 item = (sf2.c1) baseFinderFeed;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.w0(holder, item, z16, j16, ld0Var, i16, i17, z17, j17, i18, i19);
        MMActivity activity = this.Z.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        sk2.b0 b0Var = (sk2.b0) d05.z.f207384a.a(activity).e(sk2.b0.class);
        if (b0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j(b0Var.f356939r, "[forbidToShow]", null);
        }
    }
}
