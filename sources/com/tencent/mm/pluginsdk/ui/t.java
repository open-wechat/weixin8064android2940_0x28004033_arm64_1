package com.tencent.mm.pluginsdk.ui;

import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class t implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f180875d;

    public t(ImageView imageView) {
        this.f180875d = imageView;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/AvatarDrawable$Factory$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int actionMasked = motionEvent.getActionMasked();
        ImageView imageView = this.f180875d;
        if (actionMasked == 0) {
            if (imageView.getDrawable() != null && (imageView.getDrawable() instanceof v)) {
                ((v) imageView.getDrawable()).f181564r = true;
                imageView.invalidate();
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && imageView.getDrawable() != null && (imageView.getDrawable() instanceof v)) {
            ((v) imageView.getDrawable()).f181564r = false;
            imageView.invalidate();
        }
        ie0.a.i(false, this, "com/tencent/mm/pluginsdk/ui/AvatarDrawable$Factory$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
