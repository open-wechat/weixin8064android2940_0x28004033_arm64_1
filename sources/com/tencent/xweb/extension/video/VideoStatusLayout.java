package com.tencent.xweb.extension.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.xwebsdk.R;
import yf5.f;

/* loaded from: classes6.dex */
public class VideoStatusLayout extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f204255d;

    /* renamed from: e, reason: collision with root package name */
    public VideoDotPercentIndicator f204256e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f204257f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f204258g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f204259h;

    /* renamed from: i, reason: collision with root package name */
    public f f204260i;

    /* renamed from: m, reason: collision with root package name */
    public int f204261m;

    public VideoStatusLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f204261m = 1000;
        LayoutInflater.from(context).inflate(R.layout.xweb_video_status, this);
        this.f204257f = (TextView) findViewById(R.id.tv_progress);
        this.f204255d = (ImageView) findViewById(R.id.image_xweb_video_status);
        this.f204256e = (VideoDotPercentIndicator) findViewById(R.id.progress_xweb_video_status);
        this.f204258g = (TextView) findViewById(R.id.text_xweb_video_status);
        this.f204259h = (LinearLayout) findViewById(R.id.layout_xweb_video_status);
        this.f204260i = new f(this, null);
        setVisibility(8);
    }

    public void a() {
        setVisibility(0);
        removeCallbacks(this.f204260i);
        postDelayed(this.f204260i, this.f204261m);
    }

    public void setBrightProgress(int i16) {
        this.f204256e.setProgress(i16);
        this.f204256e.setVisibility(0);
        this.f204258g.setText(R.string.xweb_video_brightness);
        this.f204259h.setVisibility(0);
        this.f204255d.setImageResource(R.drawable.xweb_video_brightness_icon);
        this.f204257f.setVisibility(8);
    }

    public void setDuration(int i16) {
        this.f204261m = i16;
    }

    public void setVideoTimeProgress(String str) {
        this.f204257f.setText(str);
        this.f204257f.setVisibility(0);
        this.f204259h.setVisibility(8);
    }

    public void setVolumeProgress(int i16) {
        this.f204256e.setProgress(i16);
        this.f204256e.setVisibility(0);
        this.f204258g.setText(R.string.xweb_video_volume);
        this.f204259h.setVisibility(0);
        this.f204255d.setImageResource(R.drawable.xweb_video_volume_icon);
        this.f204257f.setVisibility(8);
    }
}
