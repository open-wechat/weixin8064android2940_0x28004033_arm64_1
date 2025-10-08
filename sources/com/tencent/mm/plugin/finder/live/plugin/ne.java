package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class ne extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f107551d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vf f107552e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne(ViewGroup viewGroup, vf vfVar) {
        super(0);
        this.f107551d = viewGroup;
        this.f107552e = vfVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f107551d.findViewById(R.id.f4w);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new he2.x0((ViewGroup) viewFindViewById, this.f107552e);
    }
}
