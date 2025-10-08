package com.tencent.mm.plugin.patmsg.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class PatTipWrapView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public View f144105d;

    public PatTipWrapView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public PatTipWrapView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f144105d = View.inflate(getContext(), R.layout.c8y, null);
    }
}
