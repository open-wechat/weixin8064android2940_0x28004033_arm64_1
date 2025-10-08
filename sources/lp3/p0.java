package lp3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.setting.UnfamiliarContactDetailUI;
import com.tencent.mm.plugin.setting.ui.setting.uo;
import com.tencent.mm.plugin.setting.ui.setting.wo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f299138d;

    public p0(r0 r0Var) {
        this.f299138d = r0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        uo uoVar = (uo) this.f299138d.f299143e.f299185l;
        UnfamiliarContactDetailUI unfamiliarContactDetailUI = uoVar.f152082b;
        m2.j("MicroMsg.UnfamiliarContactUI", "[onSuccess] size:%s cost:%sms", Integer.valueOf(unfamiliarContactDetailUI.f151361u.size()), Long.valueOf(System.currentTimeMillis() - uoVar.f152081a));
        TextView textView = unfamiliarContactDetailUI.f151352i;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(unfamiliarContactDetailUI.getString(R.string.k2o));
        sb6.append("(");
        ArrayList arrayList = unfamiliarContactDetailUI.f151361u;
        sb6.append(arrayList.size());
        sb6.append(")");
        textView.setText(sb6.toString());
        if (arrayList.size() != 0) {
            View viewFindViewById = unfamiliarContactDetailUI.findViewById(R.id.o_j);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$8", "onSuccess", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$8", "onSuccess", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = unfamiliarContactDetailUI.findViewById(R.id.i3k);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$8", "onSuccess", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$8", "onSuccess", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            wo woVar = unfamiliarContactDetailUI.f151358r;
            if (woVar != null) {
                woVar.notifyDataSetChanged();
                return;
            }
            return;
        }
        View viewFindViewById3 = unfamiliarContactDetailUI.findViewById(R.id.o_j);
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(viewFindViewById3, arrayList4.toArray(), "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$8", "onSuccess", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$8", "onSuccess", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById4 = unfamiliarContactDetailUI.findViewById(R.id.lbl);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(viewFindViewById4, arrayList5.toArray(), "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$8", "onSuccess", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$8", "onSuccess", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById5 = unfamiliarContactDetailUI.findViewById(R.id.i3k);
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(viewFindViewById5, arrayList6.toArray(), "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$8", "onSuccess", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById5.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$8", "onSuccess", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        unfamiliarContactDetailUI.f151357q.setText(unfamiliarContactDetailUI.getString(R.string.gg_));
    }
}
