package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class w3 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ Context f160892d;

    public w3(p3 p3Var, Context context) {
        this.f160892d = context;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$6");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/GalleryFooterNew$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        Context context = this.f160892d;
        if (action == 0) {
            ((TextView) view.findViewById(R.id.n81)).setTextColor(context.getResources().getColor(R.color.ab2));
            ((WeImageView) view.findViewById(R.id.n7z)).setIconColor(context.getResources().getColor(R.color.ab2));
            ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/GalleryFooterNew$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$6");
            return false;
        }
        if (motionEvent.getAction() != 1) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/GalleryFooterNew$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$6");
            return false;
        }
        ((TextView) view.findViewById(R.id.n81)).setTextColor(context.getResources().getColor(R.color.an));
        ((WeImageView) view.findViewById(R.id.n7z)).setIconColor(context.getResources().getColor(R.color.an));
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/GalleryFooterNew$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$6");
        return false;
    }
}
