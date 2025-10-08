package com.tencent.mm.plugin.flash.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class FaceNumberView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public View f129076d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f129077e;

    /* renamed from: f, reason: collision with root package name */
    public final Animation f129078f;

    public FaceNumberView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setNumber(String str) {
        m2.j("MicroMsg.FaceFlashManagerNumberView", "setNumber :%s", str);
        this.f129077e.setText(str);
    }

    public FaceNumberView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        this.f129078f = new AlphaAnimation(0.0f, 1.0f);
        LayoutInflater.from(getContext()).inflate(R.layout.aa7, (ViewGroup) this, true);
        setGravity(17);
        this.f129076d = findViewById(R.id.dny);
        this.f129077e = (TextView) findViewById(R.id.dnu);
    }
}
