package oi2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import di5.l;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class i implements k {

    /* renamed from: a, reason: collision with root package name */
    public final ListView f319972a;

    /* renamed from: b, reason: collision with root package name */
    public final e f319973b;

    /* renamed from: c, reason: collision with root package name */
    public final View f319974c;

    public i(MMActivity activity, l onHistoryClickListener, j jVar) {
        o.g(activity, "activity");
        o.g(onHistoryClickListener, "onHistoryClickListener");
        View viewFindViewById = activity.findViewById(R.id.h0r);
        o.f(viewFindViewById, "findViewById(...)");
        ListView listView = (ListView) viewFindViewById;
        this.f319972a = listView;
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.b4o, (ViewGroup) listView, false);
        o.f(viewInflate, "inflate(...)");
        this.f319974c = viewInflate;
        a();
        listView.addFooterView(viewInflate);
        e eVar = new e(this);
        this.f319973b = eVar;
        listView.setAdapter((ListAdapter) eVar);
        viewInflate.setOnClickListener(new a(this, jVar));
        listView.setOnItemClickListener(new b(onHistoryClickListener));
        listView.setOnTouchListener(new c(activity));
        g gVar = g.f319966a;
        g.f319968c.put(Integer.valueOf(hashCode()), this);
    }

    public final void a() {
        g gVar = g.f319966a;
        if (g.f319967b.getList(0).isEmpty()) {
            View view = this.f319974c;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/order/search/FinderOrderSearchHistoryLogic", "updateHistoryFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/order/search/FinderOrderSearchHistoryLogic", "updateHistoryFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f319974c;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/order/search/FinderOrderSearchHistoryLogic", "updateHistoryFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/order/search/FinderOrderSearchHistoryLogic", "updateHistoryFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
