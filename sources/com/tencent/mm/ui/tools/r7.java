package com.tencent.mm.ui.tools;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class r7 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ ShareImageRedirectUI f197390d;

    public r7(ShareImageRedirectUI shareImageRedirectUI) {
        this.f197390d = shareImageRedirectUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/ShareImageRedirectUI$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        ShareImageRedirectUI shareImageRedirectUI = this.f197390d;
        co.a.makeText(shareImageRedirectUI, R.string.j4c, 1).show();
        shareImageRedirectUI.finish();
        ie0.a.i(false, this, "com/tencent/mm/ui/tools/ShareImageRedirectUI$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
