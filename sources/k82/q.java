package k82;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    public final Context f287223a;

    /* renamed from: b, reason: collision with root package name */
    public final ViewGroup f287224b;

    /* renamed from: c, reason: collision with root package name */
    public final i82.h f287225c;

    /* renamed from: d, reason: collision with root package name */
    public final View f287226d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f287227e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f287228f;

    /* renamed from: g, reason: collision with root package name */
    public final m f287229g;

    /* renamed from: h, reason: collision with root package name */
    public z52.h f287230h;

    /* renamed from: i, reason: collision with root package name */
    public final RecyclerView f287231i;

    public q(Context context, ViewGroup parentRoot, i82.h onBatchSelect) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parentRoot, "parentRoot");
        kotlin.jvm.internal.o.g(onBatchSelect, "onBatchSelect");
        this.f287223a = context;
        this.f287224b = parentRoot;
        this.f287225c = onBatchSelect;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.aro, (ViewGroup) null);
        this.f287226d = viewInflate;
        this.f287227e = (ImageView) viewInflate.findViewById(R.id.a4f);
        LinkedList linkedList = new LinkedList();
        this.f287228f = linkedList;
        m mVar = new m(this, linkedList);
        this.f287229g = mVar;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.lqa);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setVerticalFadingEdgeEnabled(false);
        recyclerView.setVerticalScrollBarEnabled(false);
        recyclerView.setOverScrollMode(2);
        recyclerView.setAdapter(mVar);
        this.f287231i = recyclerView;
        recyclerView.N(new n(this));
    }

    public final void a() {
        View view = this.f287226d;
        if (view.getVisibility() == 0) {
            View view2 = this.f287226d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/gift/widget/GiftBatchSelectPanelWidget", "hideWidget", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/gift/widget/GiftBatchSelectPanelWidget", "hideWidget", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f287224b.removeView(view);
        }
    }
}
