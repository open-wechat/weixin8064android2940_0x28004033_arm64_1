package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* loaded from: classes12.dex */
public class ContentLoadingProgressBar extends ProgressBar {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f6722f = 0;

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f6723d;

    /* renamed from: e, reason: collision with root package name */
    public final Runnable f6724e;

    public ContentLoadingProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f6723d = new Runnable() { // from class: androidx.core.widget.ContentLoadingProgressBar$$a
            @Override // java.lang.Runnable
            public final void run() {
                int i16 = ContentLoadingProgressBar.f6722f;
                this.f6725d.setVisibility(8);
            }
        };
        this.f6724e = new Runnable() { // from class: androidx.core.widget.ContentLoadingProgressBar$$b
            @Override // java.lang.Runnable
            public final void run() {
                int i16 = ContentLoadingProgressBar.f6722f;
                ContentLoadingProgressBar contentLoadingProgressBar = this.f6726d;
                contentLoadingProgressBar.getClass();
                System.currentTimeMillis();
                contentLoadingProgressBar.setVisibility(0);
            }
        };
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeCallbacks(this.f6723d);
        removeCallbacks(this.f6724e);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f6723d);
        removeCallbacks(this.f6724e);
    }
}
