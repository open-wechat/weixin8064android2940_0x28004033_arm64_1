package com.tencent.mm.ui.chatting.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class FoldableChatTextItemView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public g4.u f190295d;

    public FoldableChatTextItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void setTagObject(MotionEvent motionEvent) {
        setTag(R.id.ohu, new int[]{(int) motionEvent.getRawX(), (int) motionEvent.getRawY()});
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        setTagObject(motionEvent);
        g4.u uVar = this.f190295d;
        if (uVar != null) {
            uVar.a(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setFoldTextListener(g gVar) {
    }

    public void setMaxHeight(int i16) {
    }

    public void setOnGestureListener(GestureDetector.OnGestureListener onGestureListener) {
        this.f190295d = new g4.u(getContext(), onGestureListener);
    }

    public FoldableChatTextItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
