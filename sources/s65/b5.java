package s65;

import android.view.View;
import android.view.WindowManager;
import com.tencent.mm.view.SmileySubGrid;
import com.tencent.mm.view.popview.AbstractPopView;

/* loaded from: classes10.dex */
public class b5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f352364d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SmileySubGrid f352365e;

    public b5(SmileySubGrid smileySubGrid, View view) {
        this.f352365e = smileySubGrid;
        this.f352364d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        SmileySubGrid smileySubGrid = this.f352365e;
        AbstractPopView abstractPopView = smileySubGrid.f200145o;
        if (abstractPopView != null) {
            abstractPopView.setVisibility(0);
            smileySubGrid.f200145o.d(this.f352364d);
            WindowManager windowManager = smileySubGrid.f200144n;
            AbstractPopView abstractPopView2 = smileySubGrid.f200145o;
            windowManager.updateViewLayout(abstractPopView2, abstractPopView2.getWindowLayoutParams());
        }
    }
}
