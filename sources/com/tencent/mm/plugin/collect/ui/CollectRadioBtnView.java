package com.tencent.mm.plugin.collect.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;

/* loaded from: classes3.dex */
public class CollectRadioBtnView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f91001d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f91002e;

    public CollectRadioBtnView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public final void a(Context context) {
        View viewInflate = ad.b(context).inflate(R.layout.f44747z6, this);
        this.f91001d = (ImageView) viewInflate.findViewById(R.id.lhw);
        this.f91002e = (TextView) viewInflate.findViewById(R.id.odf);
    }

    public void setRadioSrc(int i16) {
        this.f91001d.setImageResource(i16);
    }

    public void setTitleText(String str) {
        this.f91002e.setText(str);
    }

    public CollectRadioBtnView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a(context);
    }
}
