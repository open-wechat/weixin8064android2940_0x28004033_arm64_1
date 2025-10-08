package j52;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class w4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f277286d;

    /* renamed from: e */
    public final /* synthetic */ d5 f277287e;

    public w4(View view, d5 d5Var) {
        this.f277286d = view;
        this.f277287e = d5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveRemindRestrictConsumeUIC$onViewCreated$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        pa paVar = (pa) bv4.n0.c(pa.class);
        Context context = this.f277286d.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        Intent intent = this.f277287e.getIntent();
        ((dz0.d2) paVar).getClass();
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).getClass();
        if (intent == null) {
            intent = new Intent();
        }
        intent.setClass(activity, (Class) ((oh5.n) zp2.v0.f446741v).getValue());
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(0);
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.k(activity, arrayList2.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLiveRemindConsumeWecoinUI", "(Landroid/app/Activity;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveRemindRestrictConsumeUIC$onViewCreated$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
