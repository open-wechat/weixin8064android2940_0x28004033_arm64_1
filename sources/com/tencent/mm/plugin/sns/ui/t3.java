package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class t3 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ Context f160634d;

    /* renamed from: e */
    public final /* synthetic */ p3 f160635e;

    public t3(p3 p3Var, Context context) {
        this.f160635e = p3Var;
        this.f160634d = context;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/GalleryFooterNew$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        Context context = this.f160634d;
        p3 p3Var = this.f160635e;
        if (action == 0) {
            p3Var.f160162d.f158074l.setTextColor(context.getResources().getColor(R.color.ab2));
            p3Var.f160162d.f158070h.setIconColor(context.getResources().getColor(R.color.ab2));
            ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/GalleryFooterNew$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$3");
            return false;
        }
        if (motionEvent.getAction() != 1) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/GalleryFooterNew$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$3");
            return false;
        }
        p3Var.f160162d.f158074l.setTextColor(context.getResources().getColor(R.color.an));
        p3Var.f160162d.f158070h.setIconColor(context.getResources().getColor(R.color.an));
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/GalleryFooterNew$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$3");
        return false;
    }
}
