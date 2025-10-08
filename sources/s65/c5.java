package s65;

import android.view.View;
import android.view.WindowManager;
import com.tencent.mm.view.SmileySubGrid;
import com.tencent.mm.view.popview.AbstractPopView;

/* loaded from: classes10.dex */
public class c5 extends e5 implements Runnable {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SmileySubGrid f352375f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(SmileySubGrid smileySubGrid, a5 a5Var) {
        super(smileySubGrid, null);
        this.f352375f = smileySubGrid;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.SmileyPanel.SmileySubGrid", "LongPress run", null);
        SmileySubGrid smileySubGrid = this.f352375f;
        int i16 = smileySubGrid.f200139f;
        View childAt = smileySubGrid.getChildAt(i16 - smileySubGrid.getFirstVisiblePosition());
        if (childAt != null) {
            int i17 = smileySubGrid.f200139f;
            long itemId = smileySubGrid.getAdapter().getItemId(smileySubGrid.f200139f);
            SmileySubGrid smileySubGrid2 = this.f352404e;
            if (smileySubGrid2.hasWindowFocus() && smileySubGrid2.getWindowAttachCount() == this.f352403d) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.SmileyPanel.SmileySubGrid", "CheckForLongPress performLongPress position:[%d] id:[%d]", Integer.valueOf(i17), Long.valueOf(itemId));
                if (i16 != smileySubGrid.f200151u) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.SmileyPanel.SmileySubGrid", "jacks begin show:%d", Integer.valueOf(i16));
                    Object item = smileySubGrid.getAdapter().getItem(i16);
                    if (smileySubGrid.f200145o == null) {
                        AbstractPopView abstractPopViewA = a75.l.a(smileySubGrid.getContext(), item);
                        smileySubGrid.f200145o = abstractPopViewA;
                        smileySubGrid.f200144n.addView(abstractPopViewA, abstractPopViewA.getF200345n());
                        smileySubGrid.f200145o.setVisibility(4);
                    }
                    synchronized (smileySubGrid.f200153w) {
                        AbstractPopView abstractPopView = smileySubGrid.f200145o;
                        if (abstractPopView != null) {
                            a75.l.b(abstractPopView, item);
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.SmileyPanel.SmileySubGrid", "mPopImageView is null.", null);
                        }
                    }
                    WindowManager windowManager = smileySubGrid.f200144n;
                    AbstractPopView abstractPopView2 = smileySubGrid.f200145o;
                    windowManager.updateViewLayout(abstractPopView2, abstractPopView2.getF200345n());
                    smileySubGrid.f200145o.post(new b5(smileySubGrid, childAt));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.SmileyPanel.SmileySubGrid", "jacks already show:%d", Integer.valueOf(i16));
                }
                smileySubGrid.f200151u = i16;
                smileySubGrid.f200138e = -1;
                smileySubGrid.f200137d = 5;
                smileySubGrid.setScrollEnable(false);
            }
        }
    }
}
