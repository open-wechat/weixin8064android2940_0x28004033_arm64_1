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
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f322639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtSomeoneView f322640e;

    public j(AtSomeoneView atSomeoneView, List list) {
        this.f322640e = atSomeoneView;
        this.f322639d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        List list = this.f322639d;
        int size = list.size();
        AtSomeoneView atSomeoneView = this.f322640e;
        if (size > 0) {
            View viewFindViewById = atSomeoneView.getRootView().findViewById(R.id.giq);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = atSomeoneView.getRootView().findViewById(R.id.f40008a61);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewFindViewById3 = atSomeoneView.getRootView().findViewById(R.id.giq);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById4 = atSomeoneView.getRootView().findViewById(R.id.f40008a61);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        m mVar = atSomeoneView.f131553a2;
        mVar.f322654d = list.size();
        LinkedList linkedList = (LinkedList) mVar.f322655e;
        linkedList.clear();
        if (!x8.L0(list)) {
            linkedList.addAll(list);
        }
        mVar.notifyDataSetChanged();
    }
}
