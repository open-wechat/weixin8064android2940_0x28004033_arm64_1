package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class ef extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f106505d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef(ViewGroup viewGroup) {
        super(0);
        this.f106505d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = this.f106505d;
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(viewGroup.getContext());
        return Integer.valueOf((pgVarA.f196355b - com.tencent.mm.ui.nk.c(viewGroup.getContext())) - com.tencent.mm.ui.nk.h(viewGroup.getContext()));
    }
}
