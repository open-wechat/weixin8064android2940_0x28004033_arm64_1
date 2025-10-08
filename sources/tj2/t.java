package tj2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f365047d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f365048e;

    public t(a0 a0Var, int i16) {
        this.f365047d = a0Var;
        this.f365048e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/question/QAPostMediaWidget$refreshImageThumbView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/question/QAPostMediaWidget$refreshImageThumbView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            a0.c(this.f365047d, this.f365048e);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/question/QAPostMediaWidget$refreshImageThumbView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
