package com.tencent.mm.plugin.ipcall.ui;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class h2 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallFuncButton f134375d;

    public h2(IPCallFuncButton iPCallFuncButton) {
        this.f134375d = iPCallFuncButton;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallFuncButton$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        IPCallFuncButton iPCallFuncButton = this.f134375d;
        if (!iPCallFuncButton.f134158o) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/ipcall/ui/IPCallFuncButton$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (motionEvent.getAction() == 0) {
            if (iPCallFuncButton.f134156m) {
                if (iPCallFuncButton.f134157n) {
                    iPCallFuncButton.f134150d.setImageDrawable(iPCallFuncButton.f134152f);
                    iPCallFuncButton.f134157n = false;
                } else {
                    iPCallFuncButton.f134150d.setImageDrawable(iPCallFuncButton.f134153g);
                    iPCallFuncButton.f134157n = true;
                }
                i2 i2Var = iPCallFuncButton.f134159p;
                if (i2Var != null) {
                    i2Var.a(iPCallFuncButton.f134157n);
                }
            } else {
                Drawable drawable = iPCallFuncButton.f134153g;
                if (drawable != null) {
                    iPCallFuncButton.f134150d.setImageDrawable(drawable);
                }
            }
        } else if ((motionEvent.getAction() == 3 || motionEvent.getAction() == 1) && !iPCallFuncButton.f134156m) {
            Drawable drawable2 = iPCallFuncButton.f134152f;
            if (drawable2 != null) {
                iPCallFuncButton.f134150d.setImageDrawable(drawable2);
            }
            i2 i2Var2 = iPCallFuncButton.f134159p;
            if (i2Var2 != null) {
                i2Var2.a(false);
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/ipcall/ui/IPCallFuncButton$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
