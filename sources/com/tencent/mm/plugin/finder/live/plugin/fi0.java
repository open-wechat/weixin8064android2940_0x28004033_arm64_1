package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes3.dex */
public final class fi0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f106645d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gi0 f106646e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi0(ViewGroup viewGroup, gi0 gi0Var) {
        super(0);
        this.f106645d = viewGroup;
        this.f106646e = gi0Var;
    }

    @Override // di5.a
    public Object invoke() {
        WxRecyclerView wxRecyclerView = (WxRecyclerView) this.f106645d.findViewById(R.id.s5u);
        wxRecyclerView.setTag(this.f106646e);
        if (((Number) x52.nl.H.p()).intValue() == 0) {
            wxRecyclerView.setRemoveAnimatorWhenDetach(true);
            wxRecyclerView.setItemAnimator(null);
        }
        return wxRecyclerView;
    }
}
