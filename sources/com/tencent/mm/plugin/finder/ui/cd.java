package com.tencent.mm.plugin.finder.ui;

import android.content.res.Resources;
import android.view.ViewTreeObserver;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.cropview.CropLayout;

/* loaded from: classes7.dex */
public final class cd implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121316d;

    public cd(FinderSelectCoverUI finderSelectCoverUI) {
        this.f121316d = finderSelectCoverUI;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() throws Resources.NotFoundException {
        FinderSelectCoverUI finderSelectCoverUI = this.f121316d;
        CropLayout cropLayout = finderSelectCoverUI.f121027r;
        if (cropLayout == null) {
            kotlin.jvm.internal.o.o("cropLayout");
            throw null;
        }
        cropLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        String string = finderSelectCoverUI.getContext().getResources().getString(R.string.neu);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = finderSelectCoverUI.getContext().getResources().getString(R.string.ndv);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        String string3 = finderSelectCoverUI.getContext().getResources().getString(R.string.ndu);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        tw4.e1.C(finderSelectCoverUI.getContext(), string, "", string2, string3, true, new fe(finderSelectCoverUI), ge.f121613d, R.color.f35460cg);
    }
}
