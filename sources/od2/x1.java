package od2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveBizPrepareUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class x1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wq4.d5 f318678d;

    public x1(wq4.d5 d5Var) {
        this.f318678d = d5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveBizListAdapter$BizItemHolder$initClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = view.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        Intent intent = new Intent(activity, (Class<?>) FinderLiveBizPrepareUI.class);
        wq4.d5 d5Var = this.f318678d;
        intent.putExtra("finder_biz_live_article_url", d5Var.f397105h);
        intent.putExtra("finder_biz_live_article_title", d5Var.f397101d);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(5);
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.k(activity, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveBizListAdapter$BizItemHolder$initClick$1", "onClick", "(Landroid/view/View;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveBizListAdapter$BizItemHolder$initClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
