package as2;

import android.view.View;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f8918d;

    public c(g gVar) {
        this.f8918d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        c2 adapter;
        g gVar = this.f8918d;
        if (gVar.f8933f) {
            gVar.f8933f = false;
            View view = gVar.f8932e;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/forcenotify/ui/BaseWindow$hide$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/forcenotify/ui/BaseWindow$hide$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            try {
                ((WindowManager) ((oh5.n) gVar.f8936i).getValue()).removeView(gVar.f8932e);
            } catch (Exception unused) {
                m2.e("ForceNotify.BaseWindow", "detach from window failed", null);
            }
            l1 l1Var = (l1) gVar;
            l1Var.h().removeCallbacksAndMessages(null);
            l1Var.s();
            ArrayList arrayList2 = l1Var.f8960q;
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList2.clear();
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                ((yr2.c) it.next()).o();
            }
            RecyclerView recyclerView = l1Var.f8957n;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
            l1Var.f8957n = null;
            gVar.f8932e = null;
        }
    }
}
