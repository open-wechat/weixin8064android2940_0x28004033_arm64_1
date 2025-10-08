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
public final class i implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f278859d;

    public i(o oVar) {
        this.f278859d = oVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        o oVar = this.f278859d;
        h4 h4Var = ((zd2.d4) ((b8) oVar.f278882b).a().a(zd2.d4.class)).Y;
        if ((h4Var != null ? h4Var.f334436c : 0) == 0) {
            if (!k4.f304092a.B1()) {
                return false;
            }
            oVar.r();
            return false;
        }
        if (oVar.o()) {
            return false;
        }
        h4 h4Var2 = ((zd2.d4) ((b8) oVar.f278882b).a().a(zd2.d4.class)).Y;
        if ((h4Var2 != null ? h4Var2.f334436c : 0) <= 0) {
            return false;
        }
        m2.j(oVar.f278883c, "coundDown", null);
        View view = oVar.f278889i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "coundDown", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "coundDown", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        b8 b8Var = (b8) oVar.f278882b;
        h4 h4Var3 = ((zd2.d4) b8Var.a().a(zd2.d4.class)).Y;
        if (h4Var3 != null) {
            oVar.i();
            int i16 = h4Var3.f334436c - 1;
            h4Var3.f334436c = i16;
            TextView textView = oVar.f278898r;
            if (i16 < 10) {
                textView.setText("0" + h4Var3.f334436c);
                textView.setScaleX(1.5f);
                textView.setScaleY(1.5f);
                textView.animate().scaleX(1.0f).scaleY(1.0f).start();
            } else {
                xi0.l lVar = xi0.m.f423963a;
                h4 h4Var4 = ((zd2.d4) b8Var.a().a(zd2.d4.class)).Y;
                textView.setText(lVar.b(h4Var4 != null ? h4Var4.f334436c : 0, ":"));
            }
        }
        return true;
    }
}
