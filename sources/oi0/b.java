package oi0;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.live.core.debug.LiveDebugView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LiveDebugView f319942d;

    /* renamed from: e */
    public final /* synthetic */ Context f319943e;

    public b(LiveDebugView liveDebugView, Context context) {
        this.f319942d = liveDebugView;
        this.f319943e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/live/core/debug/LiveDebugView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LiveDebugView liveDebugView = this.f319942d;
        int currentTextColor = liveDebugView.f64573d.getCurrentTextColor();
        Context context = this.f319943e;
        if (currentTextColor == is4.a.d(context, R.color.f3)) {
            liveDebugView.f64573d.setTextColor(is4.a.d(context, R.color.aaw));
            liveDebugView.f64574e.setTextColor(is4.a.d(context, R.color.aaw));
        } else {
            liveDebugView.f64573d.setTextColor(is4.a.d(context, R.color.f3));
            liveDebugView.f64574e.setTextColor(is4.a.d(context, R.color.f3));
        }
        ie0.a.h(this, "com/tencent/mm/live/core/debug/LiveDebugView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
