package ov2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.luggage.ui.circle.AtSomeoneView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtSomeoneView f322637d;

    public i(AtSomeoneView atSomeoneView) {
        this.f322637d = atSomeoneView;
    }

    @Override // java.lang.Runnable
    public void run() {
        AtSomeoneView atSomeoneView = this.f322637d;
        if (((LinkedList) atSomeoneView.f131556d2).size() > 0) {
            View viewFindViewById = atSomeoneView.getRootView().findViewById(R.id.giq);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = atSomeoneView.getRootView().findViewById(R.id.f40008a61);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewFindViewById3 = atSomeoneView.getRootView().findViewById(R.id.giq);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById4 = atSomeoneView.getRootView().findViewById(R.id.f40008a61);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        m mVar = atSomeoneView.f131553a2;
        List list = atSomeoneView.f131556d2;
        LinkedList linkedList = new LinkedList(list);
        mVar.f322654d = ((LinkedList) list).size();
        LinkedList linkedList2 = (LinkedList) mVar.f322655e;
        linkedList2.clear();
        if (!x8.L0(linkedList)) {
            linkedList2.addAll(linkedList);
        }
        mVar.notifyDataSetChanged();
    }
}
