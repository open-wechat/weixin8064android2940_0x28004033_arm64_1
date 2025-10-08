package com.tencent.mm.plugin.voip.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.voip.video.OpenGlRender;
import com.tencent.mm.plugin.voip.video.camera.prev.CaptureView;
import com.tencent.mm.plugin.voip.widget.BaseSmallView;
import com.tencent.mm.ui.gk;

/* loaded from: classes13.dex */
public class h1 extends BaseSmallView {

    /* renamed from: h, reason: collision with root package name */
    public final TextView f166913h;

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f166914i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f166915m;

    /* renamed from: n, reason: collision with root package name */
    public final ImageView f166916n;

    public h1(Context context) {
        super(context, null);
        LayoutInflater.from(context).inflate(R.layout.d4u, this);
        this.f166916n = (ImageView) findViewById(R.id.p59);
        this.f166913h = (TextView) findViewById(R.id.f43754p83);
        this.f166915m = (TextView) findViewById(R.id.f43755p84);
        ImageView imageView = (ImageView) findViewById(R.id.f43753p82);
        this.f166914i = imageView;
        imageView.setImageDrawable(gk.e(getContext(), R.raw.icon_filled_voice_call, Color.parseColor("#07C160")));
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void c(boolean z16) {
        if (!z16) {
            super.c(false);
            return;
        }
        this.f166913h.setVisibility(8);
        TextView textView = this.f166915m;
        textView.setVisibility(0);
        textView.setText(R.string.kcl);
        textView.setContentDescription(getResources().getString(R.string.jpv));
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public boolean d() throws Resources.NotFoundException {
        super.d();
        this.f166913h.setVisibility(8);
        TextView textView = this.f166915m;
        textView.setVisibility(0);
        textView.setTextColor(Color.parseColor("#FA5151"));
        textView.setText(R.string.kc_);
        this.f166914i.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_call_end, Color.parseColor("#FA5151")));
        setContentDescription("");
        return true;
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void f() throws Resources.NotFoundException {
        this.f166914i.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_call, Color.parseColor("#07C160")));
        TextView textView = this.f166915m;
        textView.setVisibility(8);
        textView.setTextColor(Color.parseColor("#07C160"));
        this.f166913h.setVisibility(0);
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void g() throws Resources.NotFoundException {
        TextView textView = this.f166915m;
        textView.setVisibility(0);
        this.f166914i.setImageDrawable(gk.e(getContext(), R.raw.icon_filled_mike_off, Color.parseColor("#FA5151")));
        textView.setTextColor(Color.parseColor("#FA5151"));
        textView.setText(R.string.kdc);
        this.f166913h.setVisibility(8);
        super.g();
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public OpenGlRender getBeautyData() {
        return null;
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public OpenGlRender getSpatioTemporalFilterData() {
        return null;
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void k(String str) {
        TextView textView = this.f166913h;
        textView.setTextSize(1, 12.0f);
        textView.setText(str);
        setContentDescription(getContext().getString(R.string.jpx));
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void l(String str) {
        TextView textView = this.f166913h;
        textView.setTextSize(1, 14.0f);
        textView.setText(str);
        setContentDescription(String.format(getContext().getString(R.string.jpw), str));
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView, android.view.View
    public void onAnimationEnd() {
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void setCaptureView(CaptureView captureView) {
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void setVoicePlayDevice(int i16) {
        if (this.f167047e != i16) {
            this.f167047e = i16;
            TextView textView = this.f166915m;
            textView.setVisibility(0);
            ImageView imageView = this.f166914i;
            if (i16 == 1) {
                imageView.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_volume_up, Color.parseColor("#07C160")));
                textView.setText(R.string.kc9);
            } else if (i16 == 2) {
                imageView.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_ear, Color.parseColor("#07C160")));
                textView.setText(R.string.kc7);
            } else if (i16 == 3) {
                imageView.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_headset, Color.parseColor("#07C160")));
                textView.setText(R.string.kc8);
            } else if (i16 == 4) {
                imageView.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_bluetooth, Color.parseColor("#07C160")));
                textView.setText(R.string.kc6);
            }
            this.f166913h.setVisibility(8);
            super.setVoicePlayDevice(i16);
        }
    }
}
