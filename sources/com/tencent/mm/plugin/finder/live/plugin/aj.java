package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class aj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f105983d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj(ViewGroup viewGroup) {
        super(0);
        this.f105983d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = this.f105983d;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new k82.r(context, viewGroup);
    }
}
