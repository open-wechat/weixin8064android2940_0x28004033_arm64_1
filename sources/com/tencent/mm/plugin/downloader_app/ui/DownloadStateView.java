package com.tencent.mm.plugin.downloader_app.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.tencent.mm.R;
import is4.a;
import u3.f;
import u3.j;

/* loaded from: classes3.dex */
public class DownloadStateView extends AppCompatImageView {

    /* renamed from: f, reason: collision with root package name */
    public int f92010f;

    public DownloadStateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f92010f < 0) {
            return;
        }
        a.b(getContext(), 2);
        getWidth();
        getWidth();
        getWidth();
        getHeight();
        getWidth();
        Context context = getContext();
        Object obj = j.f369215a;
        f.a(context, R.color.BW_0_Alpha_0_1);
        throw null;
    }

    public void setProgress(int i16) {
        this.f92010f = i16;
        postInvalidate();
    }

    public void setProgressColor(int i16) {
    }
}
