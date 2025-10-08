package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class m extends AppCompatImageView implements r {

    /* renamed from: f */
    public final /* synthetic */ q f5504f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q qVar, Context context) {
        super(context, null, R.attr.a9);
        this.f5504f = qVar;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        a3.a(this, getContentDescription());
        setOnTouchListener(new l(this, this, qVar));
    }

    @Override // androidx.appcompat.widget.r
    public boolean c() {
        return false;
    }

    @Override // androidx.appcompat.widget.r
    public boolean d() {
        return false;
    }

    @Override // android.view.View
    public boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f5504f.o();
        return true;
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i16, int i17, int i18, int i19) {
        boolean frame = super.setFrame(i16, i17, i18, i19);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            y3.b.f(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }
}
