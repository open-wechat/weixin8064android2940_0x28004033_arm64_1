package com.tencent.mm.plugin.finder.view;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class qj implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderTagView f124844d;

    public qj(FinderTagView finderTagView) {
        this.f124844d = finderTagView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderTagView finderTagView = this.f124844d;
        if (((ArrayList) finderTagView.getTagLayout().f123653d).size() <= 1 && finderTagView.getFoldedView().isEmpty()) {
            finderTagView.d(false);
            return;
        }
        if (finderTagView.isFolded) {
            finderTagView.d(true);
            finderTagView.getOpBtn().setRotation(90.0f);
            finderTagView.getOpBtn().setOnClickListener(finderTagView.getExpandListener());
        } else {
            finderTagView.getConfig().getClass();
            finderTagView.getOpBtn().setRotation(-90.0f);
            finderTagView.getOpBtn().setOnClickListener(finderTagView.getFlodListener());
            finderTagView.d(true);
        }
    }
}
