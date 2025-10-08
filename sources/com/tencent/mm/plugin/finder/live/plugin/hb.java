package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class hb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f106856d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb(ViewGroup viewGroup) {
        super(0);
        this.f106856d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(com.tencent.mm.ui.nk.b(this.f106856d.getContext()).y);
    }
}
