package w71;

import android.graphics.Typeface;
import android.text.TextUtils;

/* loaded from: classes8.dex */
public interface h {
    float getTextSize();

    void setEllipsize(TextUtils.TruncateAt truncateAt);

    void setFakeBoldText(boolean z16);

    void setFontFamily(Typeface typeface);

    void setFontWeight(int i16);

    void setGravity(int i16);

    void setLineHeight(int i16);

    void setSingleLine(boolean z16);

    void setText(CharSequence charSequence);

    void setTextColor(int i16);

    void setTextSize(int i16, float f16);
}
