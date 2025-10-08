package com.tencent.mm.plugin.mall.ui;

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class n2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MallWalletSectionCellView f139671d;

    public n2(MallWalletSectionCellView mallWalletSectionCellView) {
        this.f139671d = mallWalletSectionCellView;
    }

    @Override // java.lang.Runnable
    public void run() {
        MallWalletSectionCellView mallWalletSectionCellView = this.f139671d;
        mallWalletSectionCellView.f139526f.getX();
        mallWalletSectionCellView.f139526f.getLeft();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.leftMargin = mallWalletSectionCellView.f139526f.getLeft();
        mallWalletSectionCellView.f139534q.setLayoutParams(layoutParams);
        View view = mallWalletSectionCellView.f139534q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mall/ui/MallWalletSectionCellView$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/mall/ui/MallWalletSectionCellView$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
