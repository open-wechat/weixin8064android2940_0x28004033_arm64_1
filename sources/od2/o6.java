package od2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import dz0.na;
import java.util.ArrayList;
import wq4.rv1;

/* loaded from: classes.dex */
public final class o6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Context f318442d;

    /* renamed from: e */
    public final /* synthetic */ rv1 f318443e;

    public o6(Context context, rv1 rv1Var) {
        this.f318442d = context;
        this.f318443e = rv1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveNoticeAdapter$onBindViewHolder$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        Context context = this.f318442d;
        kotlin.jvm.internal.o.f(context, "$context");
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_CONTACT", np2.c.e(context));
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_INFO", this.f318443e.toByteArray());
        na naVar = (na) bv4.n0.c(na.class);
        kotlin.jvm.internal.o.f(context, "$context");
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).Jc(context, intent, 1013);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveNoticeAdapter$onBindViewHolder$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
