package com.tencent.mm.ui.bizchat;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ListView;
import xw4.z;

/* loaded from: classes7.dex */
public class BizChatSearchListView extends ListView {

    /* renamed from: d, reason: collision with root package name */
    public z f186334d;

    public BizChatSearchListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        z zVar = this.f186334d;
        if (zVar != null) {
            ((BizChatSearchUI) zVar).hideVKB();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setOnTouchListener(z zVar) {
        this.f186334d = zVar;
    }

    public BizChatSearchListView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
