package com.tencent.mm.plugin.finder.profile.widget;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.profile.view.FinderFollowMoreView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f117710d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IResponse f117711e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(k0 k0Var, IResponse iResponse) {
        super(0);
        this.f117710d = k0Var;
        this.f117711e = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        List incrementList = this.f117711e.getIncrementList();
        k0 k0Var = this.f117710d;
        k0Var.f117746f = incrementList;
        if (!(incrementList == null || incrementList.isEmpty())) {
            FinderFollowMoreView finderFollowMoreViewA = k0Var.a();
            List list = k0Var.f117746f;
            kotlin.jvm.internal.o.d(list);
            finderFollowMoreViewA.getClass();
            ArrayList arrayList = finderFollowMoreViewA.f117580h;
            arrayList.clear();
            arrayList.addAll(list);
            WxRecyclerAdapter wxRecyclerAdapter = finderFollowMoreViewA.f117579g;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyDataSetChanged();
            }
        }
        return oh5.f0.f319900a;
    }
}
