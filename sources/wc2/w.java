package wc2;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.gl4;
import wq4.kf1;
import wq4.q02;

/* loaded from: classes.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e0 f390529d;

    public w(e0 e0Var) {
        this.f390529d = e0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        LinkedList<gl4> list;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/quota/widget/RestrictConsumeSettingHelper$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e0 e0Var = this.f390529d;
        e0Var.f390464c.invoke();
        q02 q02Var = e0Var.f390470i;
        if (q02Var != null) {
            v vVar = (v) ((oh5.n) e0Var.f390472k).getValue();
            vVar.getClass();
            vVar.u();
            vVar.f390528p = q02Var;
            LinkedList linkedList = vVar.f390526n;
            linkedList.clear();
            kf1 kf1Var = (kf1) q02Var.getCustom(2);
            long j16 = kf1Var != null ? kf1Var.getLong(1) : 0L;
            q02 q02Var2 = vVar.f390528p;
            if (q02Var2 != null && (list = q02Var2.getList(1)) != null) {
                for (gl4 gl4Var : list) {
                    boolean z16 = false;
                    long j17 = gl4Var.getLong(0);
                    if (j16 == gl4Var.getLong(0)) {
                        z16 = true;
                    }
                    linkedList.add(new t(j17, z16));
                }
            }
            vVar.f390527o.notifyDataSetChanged();
        }
        xc2.e.b(xc2.e.f422337a, "audience.more.morefunction.rewardlimitamount", false, false, 6, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/quota/widget/RestrictConsumeSettingHelper$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
