package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class ee extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f106502d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vf f106503e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee(ViewGroup viewGroup, vf vfVar) {
        super(0);
        this.f106502d = viewGroup;
        this.f106503e = vfVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f106502d.findViewById(R.id.f41134er1);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new he2.o0((ViewGroup) viewFindViewById, this.f106503e);
    }
}
