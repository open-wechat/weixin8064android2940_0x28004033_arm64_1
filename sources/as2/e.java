package as2;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import com.tencent.mm.R;
import com.tencent.mm.plugin.forcenotify.ui.view.StackLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import wr2.c;
import wr2.d;
import wr2.e;
import wr2.f;
import wr2.g;
import wr2.h;

/* loaded from: classes7.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g f8925d;

    public e(g gVar) {
        this.f8925d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.f8925d;
        if (gVar.f8933f) {
            return;
        }
        gVar.f8934g = oj.C();
        View viewInflate = ad.b(gVar.b()).inflate(R.layout.bbj, (ViewGroup) null);
        gVar.f8932e = viewInflate;
        kotlin.jvm.internal.o.d(viewInflate);
        l1 l1Var = (l1) gVar;
        View view = l1Var.f8932e;
        l1Var.f8957n = (RecyclerView) (view != null ? view.findViewById(R.id.m8z) : null);
        View view2 = l1Var.f8932e;
        l1Var.f8958o = view2 != null ? view2.findViewById(R.id.mqi) : null;
        View view3 = l1Var.f8932e;
        l1Var.f8959p = view3 != null ? view3.findViewById(R.id.d0_) : null;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.type = eo.h.c(26) ? 2038 : 2002;
        layoutParams.format = -2;
        layoutParams.packageName = gVar.b().getPackageName();
        layoutParams.gravity = 48;
        layoutParams.flags = 1064;
        layoutParams.horizontalMargin = gVar.b().getResources().getDimensionPixelSize(R.dimen.dv);
        layoutParams.width = -1;
        layoutParams.height = -2;
        View view4 = gVar.f8932e;
        if (view4 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view4, arrayList.toArray(), "com/tencent/mm/plugin/forcenotify/ui/BaseWindow$show$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/forcenotify/ui/BaseWindow$show$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        try {
            ((WindowManager) ((oh5.n) gVar.f8936i).getValue()).addView(gVar.f8932e, layoutParams);
        } catch (Exception unused) {
            m2.e("ForceNotify.BaseWindow", "attach to window failed!", null);
        }
        View view5 = l1Var.f8932e;
        if (view5 != null) {
            view5.setFocusableInTouchMode(true);
        }
        View view6 = l1Var.f8932e;
        if (view6 != null) {
            view6.setOnKeyListener(l1Var);
        }
        RecyclerView recyclerView = l1Var.f8957n;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
        }
        ArrayList arrayList2 = l1Var.f8960q;
        yr2.c cVar = (yr2.c) ph5.n0.i0(arrayList2);
        if (cVar == null || cVar.h() != -1) {
            arrayList2.add(yr2.i.f438965h);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((yr2.c) next).h() != -1) {
                arrayList3.add(next);
            }
        }
        arrayList2.removeAll(arrayList3);
        StackLayoutManager stackLayoutManager = new StackLayoutManager(2, is4.a.b(l1Var.b(), 8), 0.1f, true, new w0(l1Var));
        l1Var.f8956m = stackLayoutManager;
        t0 animator = l1Var.H;
        kotlin.jvm.internal.o.g(animator, "animator");
        ArrayList arrayList4 = (ArrayList) stackLayoutManager.f129170s;
        if (!arrayList4.contains(animator)) {
            arrayList4.add(animator);
        }
        RecyclerView recyclerView2 = l1Var.f8957n;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(l1Var.f8956m);
        }
        RecyclerView recyclerView3 = l1Var.f8957n;
        if (recyclerView3 != null) {
            WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.forcenotify.ui.MsgWindow$onShowWindow$2
                @Override // c75.s
                public r getItemConvert(int type) {
                    return type != -1 ? type != 0 ? type != 1 ? type != 2 ? type != 3 ? type != 5 ? new c() : new h() : new d() : new c() : new f() : new g() : new e();
                }
            }, arrayList2, false);
            wxRecyclerAdapter.f20416o = new y0(wxRecyclerAdapter, l1Var);
            recyclerView3.setAdapter(wxRecyclerAdapter);
        }
        View view7 = l1Var.f8958o;
        if (view7 != null) {
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view7, arrayList5.toArray(), "com/tencent/mm/plugin/forcenotify/ui/MsgWindow", "onShowWindow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/forcenotify/ui/MsgWindow", "onShowWindow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        RecyclerView recyclerView4 = l1Var.f8957n;
        if (recyclerView4 != null) {
            recyclerView4.post(new z0(arrayList3, l1Var));
        }
        gVar.f8933f = true;
    }
}
