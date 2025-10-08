package uk2;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingCouponCardView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final View f373616a;

    /* renamed from: b, reason: collision with root package name */
    public final FinderLiveShoppingCouponCardView f373617b;

    /* renamed from: c, reason: collision with root package name */
    public final View f373618c;

    /* renamed from: d, reason: collision with root package name */
    public di5.l f373619d;

    public c(View rootView, d72.b controller) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f373616a = rootView;
        this.f373617b = (FinderLiveShoppingCouponCardView) rootView.findViewById(R.id.f42218tg4);
        View viewFindViewById = rootView.findViewById(R.id.rhd);
        this.f373618c = viewFindViewById;
        new LinearLayoutManager(rootView.getContext(), 0, false);
        viewFindViewById.setOnClickListener(new a(this));
    }

    public static final void a(c cVar) {
        View view = cVar.f373616a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveCouponCardListWidget", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/shopping/FinderLiveCouponCardListWidget", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
