package com.tencent.mm.plugin.appbrand.widget.input.autofill;

import android.widget.AbsListView;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class y implements AbsListView.OnScrollListener {

    /* renamed from: d */
    public final /* synthetic */ AutoFillListPopupWindowBase f86098d;

    public y(AutoFillListPopupWindowBase autoFillListPopupWindowBase, t tVar) {
        this.f86098d = autoFillListPopupWindowBase;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/input/autofill/AutoFillListPopupWindowBase$PopupScrollListener", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        AutoFillListPopupWindowBase autoFillListPopupWindowBase = this.f86098d;
        if (autoFillListPopupWindowBase.f86028d != null) {
            autoFillListPopupWindowBase.getClass();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/input/autofill/AutoFillListPopupWindowBase$PopupScrollListener", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/input/autofill/AutoFillListPopupWindowBase$PopupScrollListener", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 == 1) {
            AutoFillListPopupWindowBase autoFillListPopupWindowBase = this.f86098d;
            if (!(autoFillListPopupWindowBase.f86026b.getInputMethodMode() == 2) && autoFillListPopupWindowBase.f86026b.getContentView() != null) {
                q3 q3Var = autoFillListPopupWindowBase.f86042r;
                a0 a0Var = autoFillListPopupWindowBase.f86038n;
                q3Var.removeCallbacks(a0Var);
                a0Var.run();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/input/autofill/AutoFillListPopupWindowBase$PopupScrollListener", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
