package com.tencent.mm.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.appbrand.widget.l0;

/* loaded from: classes3.dex */
public class EllipsizeLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f197863d;

    public EllipsizeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f197863d = context.obtainStyledAttributes(attributeSet, l0.f86493a).getBoolean(0, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.EllipsizeLayout.onMeasure(int, int):void");
    }
}
