package ja2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.live.widget.b8;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import md2.k4;
import qb2.h4;

/* loaded from: classes3.dex */
public final class i0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f278860d;

    public i0(k0 k0Var) {
        this.f278860d = k0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        k0 k0Var = this.f278860d;
        h4 h4Var = ((zd2.d4) ((b8) k0Var.f278865b).a().a(zd2.d4.class)).Y;
        if ((h4Var != null ? h4Var.f334436c : 0) == 0) {
            if (!k4.f304092a.B1()) {
                return false;
            }
            m2.j(k0Var.f278867d, "showCounting", null);
            View view = k0Var.f278868e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "showCounting", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "showCounting", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = k0Var.f278869f;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "showCounting", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "showCounting", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            k0Var.setVisible(0);
            return false;
        }
        h4 h4Var2 = ((zd2.d4) ((b8) k0Var.f278865b).a().a(zd2.d4.class)).Y;
        if (!(h4Var2 != null && h4Var2.f334438e == 2)) {
            h4 h4Var3 = ((zd2.d4) ((b8) k0Var.f278865b).a().a(zd2.d4.class)).Y;
            if (!(h4Var3 != null && h4Var3.f334438e == 8)) {
                return false;
            }
        }
        h4 h4Var4 = ((zd2.d4) ((b8) k0Var.f278865b).a().a(zd2.d4.class)).Y;
        if ((h4Var4 != null ? h4Var4.f334436c : 0) <= 0) {
            return false;
        }
        m2.j(k0Var.f278867d, "coundDown", null);
        k0Var.setVisible(0);
        b8 b8Var = (b8) k0Var.f278865b;
        h4 h4Var5 = ((zd2.d4) b8Var.a().a(zd2.d4.class)).Y;
        if (h4Var5 != null) {
            k0Var.h();
            h4Var5.f334436c--;
            k0Var.f278872i.setVisibility(0);
            View view3 = k0Var.f278869f;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "coundDown", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveVisitorSingleBattleBarWidget", "coundDown", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int i16 = h4Var5.f334436c;
            TextView textView = k0Var.f278871h;
            if (i16 < 10) {
                textView.setText("0" + h4Var5.f334436c);
                textView.setScaleX(1.5f);
                textView.setScaleY(1.5f);
                textView.animate().scaleX(1.0f).scaleY(1.0f).start();
            } else {
                xi0.l lVar = xi0.m.f423963a;
                h4 h4Var6 = ((zd2.d4) b8Var.a().a(zd2.d4.class)).Y;
                textView.setText(lVar.b(h4Var6 != null ? h4Var6.f334436c : 0, ":"));
            }
        }
        return true;
    }
}
