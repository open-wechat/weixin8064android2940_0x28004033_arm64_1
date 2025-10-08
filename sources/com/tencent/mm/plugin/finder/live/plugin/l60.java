package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public final class l60 extends i {

    /* renamed from: r, reason: collision with root package name */
    public static final Set f107283r;

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f107284p;

    /* renamed from: q, reason: collision with root package name */
    public final View f107285q;

    static {
        new k60(null);
        f107283r = new LinkedHashSet();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l60(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107284p = statusMonitor;
        View viewFindViewById = root.findViewById(R.id.bzp);
        this.f107285q = viewFindViewById;
        K0(8);
        viewFindViewById.setOnClickListener(new j60(this));
        md2.k4.c(md2.k4.f304092a, root, this, false, false, 12, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        super.K0(i16);
        if (i16 == 0) {
            aj0.c.e(this.f107284p, aj0.b.R4, null, 2, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return md2.k4.f304092a.g2(S0());
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }
}
