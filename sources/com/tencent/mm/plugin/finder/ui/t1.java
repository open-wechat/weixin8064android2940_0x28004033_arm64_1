package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.view.TouchableLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes9.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderBlockListSearchUI f122099d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(FinderBlockListSearchUI finderBlockListSearchUI) {
        super(0);
        this.f122099d = finderBlockListSearchUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f122099d.findViewById(R.id.bkb);
        TouchableLayout touchableLayout = (TouchableLayout) viewFindViewById;
        WxRecyclerView wxRecyclerView = (WxRecyclerView) q5.b.a(viewFindViewById, R.id.e_p);
        if (wxRecyclerView != null) {
            return new y32.e(touchableLayout, touchableLayout, wxRecyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(R.id.e_p)));
    }
}
