package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class v80 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f108651p;

    /* renamed from: q, reason: collision with root package name */
    public final int f108652q;

    /* renamed from: r, reason: collision with root package name */
    public int f108653r;

    /* renamed from: s, reason: collision with root package name */
    public final TextView f108654s;

    /* renamed from: t, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.e4 f108655t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v80(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108651p = statusMonitor;
        this.f108652q = 3;
        this.f108653r = 3;
        this.f108654s = (TextView) root.findViewById(R.id.fmo);
        this.f108655t = new com.tencent.mm.sdk.platformtools.e4("FinderLiveSwitchModeTimer", (com.tencent.mm.sdk.platformtools.d4) new t80(this), true);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1() {
        K0(0);
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f108655t;
        e4Var.d();
        e4Var.c(1000L, 1000L);
    }
}
