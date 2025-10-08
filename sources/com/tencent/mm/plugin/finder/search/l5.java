package com.tencent.mm.plugin.finder.search;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class l5 implements c5 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f118327a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.p f118328b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.p f118329c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.a f118330d;

    /* renamed from: e, reason: collision with root package name */
    public final ListView f118331e;

    /* renamed from: f, reason: collision with root package name */
    public final h5 f118332f;

    /* renamed from: g, reason: collision with root package name */
    public final View f118333g;

    public l5(MMActivity activity, boolean z16, di5.p onHistoryClickListener, di5.p onHistoryRemoveListener, di5.a onHistoryClearListener, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 2) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(onHistoryClickListener, "onHistoryClickListener");
        kotlin.jvm.internal.o.g(onHistoryRemoveListener, "onHistoryRemoveListener");
        kotlin.jvm.internal.o.g(onHistoryClearListener, "onHistoryClearListener");
        this.f118327a = z16;
        this.f118328b = onHistoryClickListener;
        this.f118329c = onHistoryRemoveListener;
        this.f118330d = onHistoryClearListener;
        View viewFindViewById = activity.findViewById(R.id.h0r);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ListView listView = (ListView) viewFindViewById;
        this.f118331e = listView;
        View viewInflate = LayoutInflater.from(activity).inflate(z16 ? R.layout.dd7 : R.layout.dd6, (ViewGroup) listView, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f118333g = viewInflate;
        b();
        listView.addFooterView(viewInflate);
        h5 h5Var = new h5(this);
        this.f118332f = h5Var;
        listView.setAdapter((ListAdapter) h5Var);
        viewInflate.setOnClickListener(new d5(this));
        listView.setOnItemClickListener(new e5(this));
        listView.setOnTouchListener(new f5(activity));
        j5.f118300c.put(Integer.valueOf(hashCode()), this);
    }

    public final void a(String str) {
        if (str != null) {
            j5.f118298a.b(str);
            View view = this.f118333g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/RingtoneSearchHistoryLogic", "onTextSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/search/RingtoneSearchHistoryLogic", "onTextSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void b() {
        j5 j5Var = j5.f118298a;
        if (j5.f118299b.getList(0).isEmpty()) {
            View view = this.f118333g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/RingtoneSearchHistoryLogic", "updateHistoryFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/search/RingtoneSearchHistoryLogic", "updateHistoryFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f118333g;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/RingtoneSearchHistoryLogic", "updateHistoryFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/search/RingtoneSearchHistoryLogic", "updateHistoryFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.search.c5
    public void update() {
        this.f118332f.notifyDataSetChanged();
    }
}
