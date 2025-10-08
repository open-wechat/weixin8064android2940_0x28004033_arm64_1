package com.tencent.mm.pluginsdk.ui.otherway;

import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f180504d;

    public f0(View view) {
        this.f180504d = view;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/otherway/OpenWayAdLineItemConvert$onBindViewHolder$4$1$2$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        View view2 = this.f180504d;
        if (action == 0) {
            LinearLayout linearLayout = (LinearLayout) view2.findViewById(R.id.hbp);
            if (linearLayout != null) {
                linearLayout.setBackgroundColor(linearLayout.getContext().getColor(R.color.f35330a));
            }
            WeImageView weImageView = (WeImageView) view2.findViewById(R.id.co6);
            if (weImageView != null) {
                weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.f35330a));
            }
        } else if (action == 1) {
            LinearLayout linearLayout2 = (LinearLayout) view2.findViewById(R.id.hbp);
            if (linearLayout2 != null) {
                linearLayout2.setBackgroundColor(linearLayout2.getContext().getColor(R.color.f35333d));
            }
            WeImageView weImageView2 = (WeImageView) view2.findViewById(R.id.co6);
            if (weImageView2 != null) {
                weImageView2.setIconColor(weImageView2.getContext().getResources().getColor(R.color.f35333d));
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/pluginsdk/ui/otherway/OpenWayAdLineItemConvert$onBindViewHolder$4$1$2$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
