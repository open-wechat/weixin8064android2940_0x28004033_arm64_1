package tm1;

import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.s20;

/* loaded from: classes6.dex */
public class i0 extends m {

    /* renamed from: b, reason: collision with root package name */
    public View f365797b;

    @Override // tm1.m
    public void c() {
    }

    @Override // tm1.m
    public void d(int i16) {
        View view = this.f365797b;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardThirdFieldView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardThirdFieldView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // tm1.m
    public void e() {
        if (this.f365797b == null) {
            this.f365797b = ((ViewStub) b(R.id.bc_)).inflate();
        }
        s20 s20Var = ((com.tencent.mm.plugin.card.ui.b0) this.f365826a).E.q0().f416328u;
        View view = this.f365797b;
        if (view != null) {
            ((TextView) view.findViewById(R.id.o5x)).setText(s20Var.f409521d);
            ((TextView) this.f365797b.findViewById(R.id.o5w)).setText(s20Var.f409522e);
            if ((((qm1.a) ((com.tencent.mm.plugin.card.ui.b0) this.f365826a).f89559f).w() && ((qm1.a) ((com.tencent.mm.plugin.card.ui.b0) this.f365826a).f89559f).v()) ? false : true) {
                ((LinearLayout.LayoutParams) ((LinearLayout) this.f365797b).getLayoutParams()).bottomMargin = 0;
            } else {
                ((LinearLayout.LayoutParams) ((LinearLayout) this.f365797b).getLayoutParams()).bottomMargin = ((com.tencent.mm.plugin.card.ui.b0) this.f365826a).f89558e.getResources().getDimensionPixelSize(R.dimen.it);
            }
        }
    }
}
