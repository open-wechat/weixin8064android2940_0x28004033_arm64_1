package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class tb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f108401d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xb f108402e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb(ViewGroup viewGroup, xb xbVar) {
        super(0);
        this.f108401d = viewGroup;
        this.f108402e = xbVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f108401d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new o62.y(context, 0, this.f108402e);
    }
}
