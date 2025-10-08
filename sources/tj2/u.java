package tj2;

import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.sdk.platformtools.m2;
import im2.e0;
import java.util.ArrayList;
import wq4.o04;

/* loaded from: classes2.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f365049d;

    public u(a0 a0Var) {
        this.f365049d = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/question/QAPostMediaWidget$refreshVideo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/question/QAPostMediaWidget$refreshVideo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        o04 o04Var = new o04();
        a0 a0Var = this.f365049d;
        ArrayList arrayList2 = a0Var.f364974m;
        if (arrayList2 != null) {
            int i16 = 0;
            for (Object obj : arrayList2) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                o04Var.getList(0).add(e0.f270956a.f((String) obj, "", (56 & 4) != 0 ? null : null, (56 & 8) != 0 ? "" : null, (56 & 16) != 0 ? "" : null, (56 & 32) != 0 ? null : null));
                i16 = i17;
            }
        }
        ((j0) n0.c(j0.class)).xd(a0Var.f364968d, new Intent(), 0L, "", o04Var, 8485);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/question/QAPostMediaWidget$refreshVideo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
