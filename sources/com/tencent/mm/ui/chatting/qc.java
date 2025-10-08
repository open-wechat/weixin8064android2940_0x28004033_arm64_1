package com.tencent.mm.ui.chatting;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class qc implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextPreviewUI f190070d;

    public qc(TextPreviewUI textPreviewUI) {
        this.f190070d = textPreviewUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/TextPreviewUI$13", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        TextPreviewUI textPreviewUI = this.f190070d;
        if (action == 0) {
            textPreviewUI.f186706x = true;
        } else if (action == 1) {
            textPreviewUI.f186706x = false;
            textPreviewUI.f186707y = false;
        } else if (action == 2 && !textPreviewUI.f186707y) {
            textPreviewUI.f186707y = true;
            textPreviewUI.f186706x = true;
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/chatting/TextPreviewUI$13", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
