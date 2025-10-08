package eq4;

import android.graphics.Point;
import android.view.Display;
import android.view.View;
import com.tencent.mm.pluginsdk.ui.seekbar.ExpandableHeroSeekBarView;

/* loaded from: classes4.dex */
public final class d implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExpandableHeroSeekBarView f223193d;

    public d(ExpandableHeroSeekBarView expandableHeroSeekBarView) {
        this.f223193d = expandableHeroSeekBarView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        Point point = new Point();
        ExpandableHeroSeekBarView expandableHeroSeekBarView = this.f223193d;
        Display display = expandableHeroSeekBarView.getDisplay();
        if (display != null) {
            display.getSize(point);
        }
        int i36 = i18 - i16;
        int i37 = i19 - i17;
        if (expandableHeroSeekBarView.getBarDynamicExpandSize().x != i36 || expandableHeroSeekBarView.getBarDynamicExpandSize().y != i37) {
            expandableHeroSeekBarView.setBarDynamicExpandSize(new Point(i36, i37));
        }
        if (i16 == i26 && i17 == i27 && i18 == i28 && i19 == i29) {
            return;
        }
        expandableHeroSeekBarView.b(false);
    }
}
