package com.tencent.mm.ui.widget;

import android.content.Context;
import android.text.SpannableString;
import android.util.AttributeSet;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import d55.g;
import kotlin.Metadata;
import oa.b;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010B%\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0011\u001a\u00020\b\u00a2\u0006\u0004\b\u000f\u0010\u0012J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0006H\u0002J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/ui/widget/PrefixEditText;", "Lcom/tencent/mm/ui/widget/MMEditText;", "", MimeTypes.BASE_TYPE_TEXT, "Loh5/f0;", "setTextWithNoTextWatcher", "Landroid/text/SpannableString;", "setTextSpanWithNoTextWatcher", "", b.INDEX, "setSelection", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class PrefixEditText extends MMEditText {
    public final String G;

    public PrefixEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.G = "";
    }

    private final void setTextSpanWithNoTextWatcher(SpannableString spannableString) {
    }

    private final void setTextWithNoTextWatcher(String str) {
    }

    @Override // com.tencent.mm.ui.widget.MMEditText, d55.g
    public g getRealEditText() {
        return this;
    }

    @Override // com.tencent.mm.ui.widget.MMEditText, android.widget.TextView
    public void onSelectionChanged(int i16, int i17) {
        String str = this.G;
        if (!x8.K0(str)) {
            int length = str.length();
            int i18 = i16 < length ? length : i16;
            if (i17 >= length) {
                length = i17;
            }
            if (i16 != i18 || i17 != length) {
                m2.j("Finder.PrefixEditText", "onSelectionChanged : " + i16 + "--" + i17 + " pos:" + i18 + "--" + length, null);
                try {
                    super.setSelection(i18, length);
                } catch (IndexOutOfBoundsException unused) {
                }
            }
        }
        super.onSelectionChanged(i16, i17);
    }

    @Override // com.tencent.mm.ui.widget.MMEditText, android.widget.EditText, d55.g
    public void setSelection(int i16) {
        try {
            super.setSelection(i16);
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    @Override // com.tencent.mm.ui.widget.MMEditText, android.widget.EditText
    public void setSelection(int i16, int i17) {
        try {
            super.setSelection(i16, i17);
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    public PrefixEditText(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.G = "";
    }
}
