package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class AppCompatRatingBar extends RatingBar {

    /* renamed from: d, reason: collision with root package name */
    public final k0 f5229d;

    public AppCompatRatingBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f35222i9);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        Bitmap bitmap = this.f5229d.f5485b;
        if (bitmap != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmap.getWidth() * getNumStars(), i16, 0), getMeasuredHeight());
        }
    }

    public AppCompatRatingBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        k0 k0Var = new k0(this);
        this.f5229d = k0Var;
        k0Var.a(attributeSet, i16);
    }
}
