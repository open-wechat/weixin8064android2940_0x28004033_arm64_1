package com.tencent.mm.plugin.finder.search;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class j4 implements c5 {

    /* renamed from: a, reason: collision with root package name */
    public final ListView f118293a;

    /* renamed from: b, reason: collision with root package name */
    public final f4 f118294b;

    /* renamed from: c, reason: collision with root package name */
    public final View f118295c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f118296d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f118297e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j4(MMActivity activity, di5.l onHistoryClickListener) {
        this(activity, false, false, onHistoryClickListener, null);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(onHistoryClickListener, "onHistoryClickListener");
    }

    public final void a() {
        h4 h4Var = h4.f118275a;
        h4.f118277c.remove(Integer.valueOf(hashCode()));
    }

    public final void b(String str) {
        boolean zK0 = x8.K0(str);
        ListView listView = this.f118293a;
        if (zK0) {
            listView.setVisibility(0);
        } else {
            listView.setVisibility(8);
        }
    }

    public final void c(String str) {
        if (str != null) {
            h4.f118275a.b(str);
            View view = this.f118295c;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderSearchHistoryLogic", "onTextSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderSearchHistoryLogic", "onTextSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void d() {
        h4 h4Var = h4.f118275a;
        if (h4.f118276b.getList(0).isEmpty()) {
            View view = this.f118295c;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderSearchHistoryLogic", "updateHistoryFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderSearchHistoryLogic", "updateHistoryFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f118295c;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderSearchHistoryLogic", "updateHistoryFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/search/FinderSearchHistoryLogic", "updateHistoryFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.search.c5
    public void update() {
        this.f118294b.notifyDataSetChanged();
    }

    public j4(MMActivity activity, boolean z16, boolean z17, di5.l onHistoryClickListener, b5 b5Var) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(onHistoryClickListener, "onHistoryClickListener");
        View viewFindViewById = activity.findViewById(R.id.h0r);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ListView listView = (ListView) viewFindViewById;
        this.f118293a = listView;
        this.f118296d = z16;
        this.f118297e = z17;
        View viewInflate = LayoutInflater.from(activity).inflate(z16 ? z17 ? R.layout.ajd : R.layout.ajc : z17 ? R.layout.b8d : R.layout.b8c, (ViewGroup) listView, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f118295c = viewInflate;
        d();
        listView.addFooterView(viewInflate);
        f4 f4Var = new f4(this);
        this.f118294b = f4Var;
        listView.setAdapter((ListAdapter) f4Var);
        viewInflate.setOnClickListener(new b4(this, b5Var));
        listView.setOnItemClickListener(new c4(onHistoryClickListener));
        listView.setOnTouchListener(new d4(activity));
        h4 h4Var = h4.f118275a;
        h4.f118277c.put(Integer.valueOf(hashCode()), this);
    }
}
