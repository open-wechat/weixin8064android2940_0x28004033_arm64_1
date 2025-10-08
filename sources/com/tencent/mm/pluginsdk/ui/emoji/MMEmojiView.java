package com.tencent.mm.pluginsdk.ui.emoji;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.gif.k;
import com.tencent.mm.plugin.gif.u;
import com.tencent.mm.storage.emotion.EmojiInfo;
import cu1.h;
import gz.g;
import is4.a;
import qt1.s;

/* loaded from: classes10.dex */
public class MMEmojiView extends MMAnimateView {

    /* renamed from: n */
    public EmojiInfo f180383n;

    /* renamed from: o */
    public int f180384o;

    /* renamed from: p */
    public int f180385p;

    /* renamed from: q */
    public boolean f180386q;

    public MMEmojiView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
        z(context);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        float fE;
        super.setImageDrawable(drawable);
        if (drawable == null || this.f180383n == null) {
            return;
        }
        if (drawable instanceof k) {
            fE = ((k) drawable).e();
        } else if (drawable instanceof u) {
            fE = ((u) drawable).e();
        } else if (!(drawable instanceof BitmapDrawable)) {
            return;
        } else {
            fE = 1.0f;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth() / fE;
        float intrinsicHeight = drawable.getIntrinsicHeight() / fE;
        if (this.f180386q) {
            EmojiInfo emojiInfo = this.f180383n;
            if (emojiInfo.field_width == 0 || emojiInfo.field_height == 0) {
                emojiInfo.field_width = (int) intrinsicWidth;
                emojiInfo.field_height = (int) intrinsicHeight;
                ((h) ((g) ((s) n0.c(s.class))).aa()).m(this.f180383n);
            }
        }
    }

    public void setIsMaxSizeLimit(boolean z16) {
        if (!z16) {
            setMaxHeight(Integer.MAX_VALUE);
            setMaxHeight(Integer.MAX_VALUE);
        } else {
            setAdjustViewBounds(true);
            setMaxWidth(this.f180384o);
            setMaxHeight(this.f180384o);
        }
    }

    public void setMaxSize(int i16) {
        this.f180384o = i16;
    }

    public void setUpdateEmojiSize(boolean z16) {
        this.f180386q = z16;
    }

    public final void z(Context context) {
        this.f180384o = context.getResources().getDimensionPixelSize(R.dimen.wm);
        this.f180385p = context.getResources().getDimensionPixelSize(R.dimen.wl);
        a.B(context);
        setAdjustViewBounds(true);
        setMaxWidth(this.f180384o);
        setMaxHeight(this.f180384o);
        setMinimumWidth(this.f180385p);
        setMinimumHeight(this.f180385p);
    }

    public MMEmojiView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f180386q = false;
        z(context);
    }
}
