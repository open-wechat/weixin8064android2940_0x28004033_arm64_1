package com.tencent.mm.pluginsdk.ui.emoji;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.emoji.view.EmojiStatusView;
import com.tencent.mm.feature.emoji.api.w5;
import com.tencent.mm.feature.emoji.m0;
import com.tencent.mm.storage.emotion.EmojiInfo;
import kotlin.jvm.internal.o;
import up.h;
import yp.d;
import yp.r;

/* loaded from: classes10.dex */
public class ChattingEmojiView extends EmojiStatusView {

    /* renamed from: r */
    public int f180379r;

    /* renamed from: s */
    public int f180380s;

    /* renamed from: t */
    public IEmojiInfo f180381t;

    /* renamed from: u */
    public String f180382u;

    public ChattingEmojiView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i16, int i17) {
        int intrinsicWidth;
        int intrinsicHeight;
        IEmojiInfo iEmojiInfo;
        super.onMeasure(i16, i17);
        if (getStatus() == 1 || (iEmojiInfo = this.f180381t) == null) {
            intrinsicWidth = getIntrinsicWidth();
            intrinsicHeight = getIntrinsicHeight();
        } else {
            int width = (int) (iEmojiInfo.getWidth() * getEmojiDensityScale());
            int height = (int) (this.f180381t.getHeight() * getEmojiDensityScale());
            if (width <= 0) {
                width = this.f180379r;
            }
            if (height <= 0) {
                height = this.f180379r;
            }
            intrinsicWidth = Math.max(0, width);
            intrinsicHeight = Math.max(0, height);
        }
        if (intrinsicWidth <= 0) {
            intrinsicWidth = this.f180379r;
        }
        if (intrinsicHeight <= 0) {
            intrinsicHeight = this.f180379r;
        }
        int i18 = this.f180380s;
        if (intrinsicHeight < i18 || intrinsicWidth < i18) {
            if (intrinsicWidth < intrinsicHeight) {
                intrinsicHeight = (int) (intrinsicHeight * (i18 / intrinsicWidth));
                intrinsicWidth = i18;
            } else if (intrinsicHeight < intrinsicWidth) {
                intrinsicWidth = (int) (intrinsicWidth * (i18 / intrinsicHeight));
                intrinsicHeight = i18;
            } else {
                intrinsicWidth = i18;
                intrinsicHeight = intrinsicWidth;
            }
        }
        int i19 = this.f180379r;
        if (intrinsicWidth > i19 || intrinsicHeight > i19) {
            if (intrinsicWidth > intrinsicHeight) {
                intrinsicHeight = (int) (intrinsicHeight * (i19 / intrinsicWidth));
                intrinsicWidth = i19;
            } else if (intrinsicHeight > intrinsicWidth) {
                intrinsicWidth = (int) (intrinsicWidth * (i19 / intrinsicHeight));
                intrinsicHeight = i19;
            } else {
                intrinsicWidth = i19;
                intrinsicHeight = intrinsicWidth;
            }
        }
        setMeasuredDimension(intrinsicWidth, intrinsicHeight);
    }

    public void setChattingEmojiMaxSize(int i16) {
        this.f180379r = i16;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
    }

    public void z() {
        if (this.f180381t == null) {
            ((m0) ((w5) n0.c(w5.class))).getClass();
            h.f374649a.b(this);
            return;
        }
        setStatusNotify(0);
        w5 w5Var = (w5) n0.c(w5.class);
        IEmojiInfo emojiInfo = this.f180381t;
        String cacheKey = this.f180382u;
        ((m0) w5Var).getClass();
        o.g(emojiInfo, "emojiInfo");
        o.g(cacheKey, "cacheKey");
        h hVar = h.f374649a;
        r.g(new d((EmojiInfo) emojiInfo, this, cacheKey), false, 1, null);
    }

    public ChattingEmojiView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f180379r = context.getResources().getDimensionPixelSize(R.dimen.wm);
        this.f180380s = context.getResources().getDimensionPixelSize(R.dimen.wl);
        setDefaultImageResource(0);
        setGameUseCover(false);
    }
}
