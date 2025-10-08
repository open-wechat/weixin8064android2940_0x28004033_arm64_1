package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class DialNumberButton extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public TextView f134049d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f134050e;

    public DialNumberButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(getContext()).inflate(R.layout.f44811a45, this);
        this.f134049d = (TextView) findViewById(R.id.cye);
        this.f134050e = (TextView) findViewById(R.id.cyf);
        if (eo.h.c(16)) {
            this.f134049d.setTypeface(Typeface.create("sans-serif-light", 0));
            this.f134050e.setTypeface(Typeface.create("sans-serif-normal", 0));
        }
        setClipChildren(false);
        setClipToPadding(false);
    }

    public String getNumberText() {
        return this.f134049d.getText().toString();
    }

    public String getOtherText() {
        return this.f134050e.getText().toString();
    }

    public void setInTalkUIMode(boolean z16) {
        if (z16) {
            if ("#".equals(this.f134049d.getText()) || "*".equals(this.f134049d.getText())) {
                this.f134049d.setTextColor(getContext().getResources().getColor(R.color.f35715jt));
            } else {
                this.f134049d.setTextColor(getContext().getResources().getColor(R.color.f35717jv));
            }
            this.f134050e.setTextColor(getContext().getResources().getColor(R.color.f35715jt));
            setBackgroundDrawable(getResources().getDrawable(R.drawable.f38158r7));
            return;
        }
        if ("#".equals(this.f134049d.getText()) || "*".equals(this.f134049d.getText())) {
            this.f134049d.setTextColor(getContext().getResources().getColor(R.color.f35715jt));
        } else {
            this.f134049d.setTextColor(getContext().getResources().getColor(R.color.f35716ju));
        }
        this.f134050e.setTextColor(getContext().getResources().getColor(R.color.f35715jt));
        setBackgroundDrawable(getResources().getDrawable(R.drawable.f38159r8));
    }
}
