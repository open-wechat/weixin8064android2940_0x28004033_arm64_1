package com.tencent.mm.plugin.finder.search;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f5 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ MMActivity f118256d;

    public f5(MMActivity mMActivity) {
        this.f118256d = mMActivity;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/RingtoneSearchHistoryLogic$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        this.f118256d.hideVKB();
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/search/RingtoneSearchHistoryLogic$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
