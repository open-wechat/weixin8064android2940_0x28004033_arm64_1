package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class s3 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ Context f160537d;

    /* renamed from: e */
    public final /* synthetic */ p3 f160538e;

    public s3(p3 p3Var, Context context) {
        this.f160538e = p3Var;
        this.f160537d = context;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/GalleryFooterNew$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        Context context = this.f160537d;
        p3 p3Var = this.f160538e;
        if (action == 0) {
            p3Var.f160162d.f158073k.setTextColor(context.getResources().getColor(R.color.ab2));
            b4 b4Var = p3Var.f160162d;
            if (!b4Var.f158069g) {
                b4Var.f158068f.setIconColor(context.getResources().getColor(R.color.ab2));
            }
            ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/GalleryFooterNew$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$2");
            return false;
        }
        if (motionEvent.getAction() != 1) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/GalleryFooterNew$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$2");
            return false;
        }
        p3Var.f160162d.f158073k.setTextColor(context.getResources().getColor(R.color.an));
        b4 b4Var2 = p3Var.f160162d;
        if (!b4Var2.f158069g) {
            b4Var2.f158068f.setIconColor(context.getResources().getColor(R.color.an));
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/GalleryFooterNew$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$2");
        return false;
    }
}
