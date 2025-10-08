package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class ni0 extends e {

    /* renamed from: p, reason: collision with root package name */
    public View f107571p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f107572q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni0(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107572q = oh5.h.a(new ji0(this));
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
}
