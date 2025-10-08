package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.view.x2c.X2CLinearLayout;

/* loaded from: classes7.dex */
public class ConversationFolderItemView extends X2CLinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public static final Class f194368d;

    static {
        try {
            Class<?> cls = Class.forName("android.view.View$PerformClick");
            f194368d = cls;
            com.tencent.mm.sdk.platformtools.m2.j("ConversationFolderItemV", "processName, performClick = %s", com.tencent.mm.app.z.f51272c, Integer.valueOf(cls.hashCode()));
        } catch (ClassNotFoundException unused) {
            com.tencent.mm.sdk.platformtools.m2.s("ConversationFolderItemV", "ClassNotFoundException for android.view.View$PerformClick", null);
        }
    }

    public ConversationFolderItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        if (!(getTag() instanceof b4)) {
            super.onMeasure(i16, i17);
            return;
        }
        b4 b4Var = (b4) getTag();
        if (b4Var.f194570r == 0) {
            super.onMeasure(i16, View.MeasureSpec.makeMeasureSpec(b4Var.f194569q, 1073741824));
        } else {
            super.onMeasure(i16, i17);
        }
    }

    @Override // android.view.View
    public boolean post(Runnable runnable) {
        if (runnable != null && runnable.getClass() == f194368d && (getTag() instanceof b4)) {
            runnable = new z2(this, runnable);
        }
        return super.post(runnable);
    }

    public ConversationFolderItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
