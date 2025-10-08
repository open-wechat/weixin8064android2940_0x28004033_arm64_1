package lp3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.setting.UnfamiliarContactDetailUI;
import com.tencent.mm.plugin.setting.ui.setting.uo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f299141d;

    public q0(r0 r0Var) {
        this.f299141d = r0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        uo uoVar = (uo) this.f299141d.f299143e.f299185l;
        uoVar.getClass();
        m2.e("MicroMsg.UnfamiliarContactUI", "[onError]", null);
        UnfamiliarContactDetailUI unfamiliarContactDetailUI = uoVar.f152082b;
        View viewFindViewById = unfamiliarContactDetailUI.findViewById(R.id.o_j);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$8", "onError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$8", "onError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = unfamiliarContactDetailUI.findViewById(R.id.lbl);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$8", "onError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$8", "onError", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        unfamiliarContactDetailUI.f151357q.setText(unfamiliarContactDetailUI.getString(R.string.k2u));
    }
}
