package com.tencent.mm.plugin.location.ui.impl;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class g2 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public float f136144d = 0.0f;

    /* renamed from: e, reason: collision with root package name */
    public float f136145e = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x1 f136146f;

    public g2(x1 x1Var) {
        this.f136146f = x1Var;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/location/ui/impl/TrackMapUI$7", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        x1 x1Var = this.f136146f;
        x1Var.T.setSelected(false);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f136144d = motionEvent.getX();
            this.f136145e = motionEvent.getY();
        } else if (action == 1 && (Math.abs(motionEvent.getX() - this.f136144d) > 10.0f || Math.abs(motionEvent.getY() - this.f136145e) > 10.0f)) {
            x1Var.F("move_map_poi");
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/location/ui/impl/TrackMapUI$7", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
