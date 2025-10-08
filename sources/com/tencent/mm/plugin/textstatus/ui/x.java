package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class x implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f164428d;

    public x(Context context) {
        this.f164428d = context;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/LongTextView$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 1) {
            f64.o.g(f64.o.f226133a, this.f164428d, 85L, null, null, 0L, 0L, 0L, 0L, null, null, 0L, 2044, null);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/textstatus/ui/LongTextView$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
