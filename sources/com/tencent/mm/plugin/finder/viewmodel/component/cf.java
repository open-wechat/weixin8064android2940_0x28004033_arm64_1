package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class cf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jf f125981d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf(jf jfVar) {
        super(0);
        this.f125981d = jfVar;
    }

    @Override // di5.a
    public Object invoke() {
        RefreshLoadMoreLayout refreshLoadMoreLayoutC3;
        jf jfVar = this.f125981d;
        View rootView = jfVar.getRootView();
        ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
        if (viewGroup == null || (refreshLoadMoreLayoutC3 = jfVar.C3(viewGroup)) == null) {
            return null;
        }
        return refreshLoadMoreLayoutC3.getRecyclerView();
    }
}
