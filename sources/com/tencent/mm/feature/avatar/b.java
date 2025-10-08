package com.tencent.mm.feature.avatar;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class b implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f62033d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f62034e;

    public b(f fVar, View view) {
        this.f62033d = fVar;
        this.f62034e = view;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/avatar/AnyProcessAvatarAttacher$AvatarBitmapDrawable$attachToView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int actionMasked = motionEvent.getActionMasked();
        f fVar = this.f62033d;
        String str = fVar.f62046a;
        Objects.toString(this.f62034e);
        if (actionMasked == 0) {
            fVar.f62049d = true;
            fVar.invalidateSelf();
        } else if (actionMasked == 1 || actionMasked == 3) {
            fVar.f62049d = false;
            fVar.invalidateSelf();
        }
        ie0.a.i(false, this, "com/tencent/mm/feature/avatar/AnyProcessAvatarAttacher$AvatarBitmapDrawable$attachToView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
