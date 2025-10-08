package com.tencent.mm.pluginsdk.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public abstract class ProfileItemView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f179525d;

    public ProfileItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public abstract void a();

    public abstract int getLayout();

    public ProfileItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        LayoutInflater.from(context).inflate(getLayout(), this);
        a();
    }
}
