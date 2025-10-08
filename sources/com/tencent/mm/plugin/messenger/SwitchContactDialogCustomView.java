package com.tencent.mm.plugin.messenger;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import rt.z;

/* loaded from: classes.dex */
public class SwitchContactDialogCustomView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f139838d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f139839e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f139840f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f139841g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f139842h;

    public SwitchContactDialogCustomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(context).inflate(R.layout.f44092du, this);
        this.f139838d = (TextView) findViewById(R.id.obc);
        this.f139839e = (TextView) findViewById(R.id.cgi);
        this.f139840f = (ImageView) findViewById(R.id.f42633kv1);
        this.f139841g = (TextView) findViewById(R.id.f40666cu2);
        this.f139842h = (TextView) findViewById(R.id.nqa);
    }

    public void setContent(String str) {
        this.f139839e.setText(str);
    }

    public void setDesc(String str) {
        this.f139841g.setText(str);
    }

    public void setOnPhotoOnClick(View.OnClickListener onClickListener) {
        ImageView imageView = this.f139840f;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void setPhoto(String str) {
        ((w) ((z) n0.c(z.class))).aa(this.f139840f, str);
    }

    public void setSubDesc(String str) {
        this.f139842h.setText(str);
    }

    public void setTilte(String str) {
        this.f139838d.setText(str);
    }
}
