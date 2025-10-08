package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class ai0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f105981d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gi0 f105982e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai0(ViewGroup viewGroup, gi0 gi0Var) {
        super(0);
        this.f105981d = viewGroup;
        this.f105982e = gi0Var;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f105981d.findViewById(R.id.s5r);
        viewFindViewById.setOnClickListener(new zh0(this.f105982e));
        return viewFindViewById;
    }
}
