package com.tencent.mm.plugin.finder.ui;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes.dex */
public final class a8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveNormalOccupyUI5 f121190d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(FinderLiveNormalOccupyUI5 finderLiveNormalOccupyUI5) {
        super(0);
        this.f121190d = finderLiveNormalOccupyUI5;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveNormalOccupyUI5 finderLiveNormalOccupyUI5 = this.f121190d;
        WxRecyclerView wxRecyclerView = (WxRecyclerView) finderLiveNormalOccupyUI5.findViewById(R.id.f43448o30);
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(finderLiveNormalOccupyUI5, 1, false));
        return wxRecyclerView;
    }
}
