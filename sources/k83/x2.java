package k83;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.widget.ScreenCastBigView;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public final class x2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g3 f287677d;

    public x2(g3 g3Var) {
        this.f287677d = g3Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        g3 g3Var;
        Object next;
        List list = (List) obj;
        kotlin.jvm.internal.o.d(list);
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            g3Var = this.f287677d;
            if (!zHasNext) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.o.b(((com.tencent.mm.plugin.multitalk.ui.t) next).f141488b, g3Var.i().getCurrentUsername())) {
                    break;
                }
            }
        }
        com.tencent.mm.plugin.multitalk.ui.t tVar = (com.tencent.mm.plugin.multitalk.ui.t) next;
        if (tVar != null) {
            int i16 = tVar.f141494h;
            if (i16 == 102) {
                g3Var.i().e(true);
                return;
            }
            if (i16 != 104 && i16 != 100) {
                ScreenCastBigView screenCastBigViewI = g3Var.i();
                int i17 = screenCastBigViewI.f141548e;
                if (i17 == 2 || i17 == 3) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ScreenCastBigView", "dismissPauseOrStop", null);
                    screenCastBigViewI.d();
                    return;
                }
                return;
            }
            ScreenCastBigView screenCastBigViewI2 = g3Var.i();
            screenCastBigViewI2.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ScreenCastBigView", "showStop", null);
            View view = screenCastBigViewI2.f141551h;
            if (view != null) {
                screenCastBigViewI2.removeView(view);
                screenCastBigViewI2.f141551h = null;
            }
            TextView textView = new TextView(screenCastBigViewI2.getContext());
            textView.setTextColor(textView.getResources().getColor(R.color.f35393an));
            textView.setText(R.string.h2t);
            textView.setTextSize(0, is4.a.b(textView.getContext(), 17));
            ah0.v.V(new n5(screenCastBigViewI2, textView));
        }
    }
}
