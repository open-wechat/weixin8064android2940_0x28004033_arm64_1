package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes3.dex */
public final class pb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f107811d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xb f107812e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb(ViewGroup viewGroup, xb xbVar) {
        super(0);
        this.f107811d = viewGroup;
        this.f107812e = xbVar;
    }

    @Override // di5.a
    public Object invoke() {
        WxRecyclerView wxRecyclerView = (WxRecyclerView) this.f107811d.findViewById(R.id.awj);
        wxRecyclerView.setTag(this.f107812e);
        if (((Number) x52.nl.H.p()).intValue() == 0) {
            wxRecyclerView.setRemoveAnimatorWhenDetach(true);
            wxRecyclerView.setItemAnimator(null);
        }
        return wxRecyclerView;
    }
}
