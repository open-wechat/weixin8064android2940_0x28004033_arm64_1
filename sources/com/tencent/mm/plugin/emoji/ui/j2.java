package com.tencent.mm.plugin.emoji.ui;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class j2 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiPaidUI f92623d;

    public j2(EmojiPaidUI emojiPaidUI) {
        this.f92623d = emojiPaidUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmojiPaidUI$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        float rawX = motionEvent.getRawX();
        EmojiPaidUI emojiPaidUI = this.f92623d;
        emojiPaidUI.f92414J = rawX;
        emojiPaidUI.K = motionEvent.getRawY();
        ie0.a.i(false, this, "com/tencent/mm/plugin/emoji/ui/EmojiPaidUI$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
