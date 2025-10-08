package com.tencent.mm.ui.tools;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class m1 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.e4 f197252d;

    public m1(CropImageNewUI cropImageNewUI, com.tencent.mm.sdk.platformtools.e4 e4Var) {
        this.f197252d = e4Var;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/CropImageNewUI$18", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f197252d;
        if (action == 0) {
            e4Var.c(200L, 200L);
        } else if (action == 1) {
            e4Var.d();
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/tools/CropImageNewUI$18", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
