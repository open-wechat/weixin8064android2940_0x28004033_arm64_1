package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.view.FinderLoadBar;

/* loaded from: classes2.dex */
public final class bs extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pi f125886d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderHomeTabFragment f125887e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs(pi piVar, FinderHomeTabFragment finderHomeTabFragment) {
        super(0);
        this.f125886d = piVar;
        this.f125887e = finderHomeTabFragment;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById;
        int i16 = this.f125887e.f121578n;
        pi piVar = this.f125886d;
        piVar.c(i16);
        FinderLoadBar finderLoadBar = piVar.f127421j;
        if (finderLoadBar != null) {
            finderLoadBar.setVisibility(8);
        }
        View view = piVar.f127412a.f219940f;
        if (view != null && (viewFindViewById = view.findViewById(R.id.nvk)) != null) {
            viewFindViewById.requestLayout();
            viewFindViewById.invalidate();
        }
        return oh5.f0.f319900a;
    }
}
