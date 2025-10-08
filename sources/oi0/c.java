package oi0;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.live.core.debug.LiveDebugView;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LiveDebugView f319944d;

    /* renamed from: e */
    public final /* synthetic */ Context f319945e;

    public c(LiveDebugView liveDebugView, Context context) {
        this.f319944d = liveDebugView;
        this.f319945e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/live/core/debug/LiveDebugView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LiveDebugView liveDebugView = this.f319944d;
        int visibility = liveDebugView.f64573d.getVisibility();
        Context context = this.f319945e;
        if (visibility == 0) {
            o.e(view, "null cannot be cast to non-null type android.widget.Button");
            ((Button) view).setText(is4.a.r(context, R.string.gcg));
            liveDebugView.f64573d.setVisibility(4);
            liveDebugView.f64574e.setVisibility(4);
        } else {
            o.e(view, "null cannot be cast to non-null type android.widget.Button");
            ((Button) view).setText(is4.a.r(context, R.string.gcf));
            liveDebugView.f64573d.setVisibility(0);
            liveDebugView.f64574e.setVisibility(0);
        }
        ie0.a.h(this, "com/tencent/mm/live/core/debug/LiveDebugView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
