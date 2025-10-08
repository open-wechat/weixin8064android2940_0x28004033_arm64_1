package com.tencent.mm.ui.chatting;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class gd implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextPreviewUI f189575d;

    public gd(TextPreviewUI textPreviewUI) {
        this.f189575d = textPreviewUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/TextPreviewUI$7", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        TextPreviewUI textPreviewUI = this.f189575d;
        if (action == 0) {
            textPreviewUI.F = true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3 || motionEvent.getAction() == 4) {
            textPreviewUI.F = false;
            if (textPreviewUI.f186690e.getMovementMethod() == null) {
                textPreviewUI.f186690e.post(new fd(this));
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/chatting/TextPreviewUI$7", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
