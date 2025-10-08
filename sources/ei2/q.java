package ei2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.nearby.ui.special.fragment.LiveThemeTagFragment;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.ui.component.UIComponent;
import fi2.p0;
import java.util.LinkedList;
import kotlinx.coroutines.y0;

/* loaded from: classes9.dex */
public final class q extends UIComponent {

    /* renamed from: d */
    public vh2.h f221581d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(AppCompatActivity act) {
        super(act);
        kotlin.jvm.internal.o.g(act, "act");
    }

    public final int B3() {
        vh2.h hVar = this.f221581d;
        LiveThemeTagFragment liveThemeTagFragment = null;
        if (hVar == null) {
            kotlin.jvm.internal.o.o("mainViewCallback");
            throw null;
        }
        p0 p0Var = (p0) ((oh5.n) hVar.f381786k).getValue();
        FinderViewPager finderViewPager = p0Var.f229569f;
        int currentItem = finderViewPager != null ? finderViewPager.getCurrentItem() : p0Var.f229571h;
        if (currentItem >= 0) {
            LinkedList linkedList = p0Var.f229568e;
            if (currentItem < linkedList.size() && linkedList.size() != 0) {
                liveThemeTagFragment = (LiveThemeTagFragment) linkedList.get(currentItem);
            }
        }
        return liveThemeTagFragment != null ? liveThemeTagFragment.getF114601s() : hVar.f381780e;
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x022a  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r22) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ei2.q.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        vh2.h hVar = this.f221581d;
        if (hVar == null) {
            kotlin.jvm.internal.o.o("mainViewCallback");
            throw null;
        }
        hVar.f381787l.f229588b.dead();
        p0 p0Var = (p0) ((oh5.n) hVar.f381786k).getValue();
        p0Var.f229572i.dead();
        p0Var.f229569f = null;
        p0Var.f229570g = null;
        y0.e(hVar.f381777b, null, 1, null);
        y0.e(hVar.f381778c, null, 1, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        if (this.f221581d != null) {
            return;
        }
        kotlin.jvm.internal.o.o("mainViewCallback");
        throw null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (this.f221581d != null) {
            return;
        }
        kotlin.jvm.internal.o.o("mainViewCallback");
        throw null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        super.onStart();
        if (this.f221581d != null) {
            return;
        }
        kotlin.jvm.internal.o.o("mainViewCallback");
        throw null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        if (this.f221581d != null) {
            return;
        }
        kotlin.jvm.internal.o.o("mainViewCallback");
        throw null;
    }
}
