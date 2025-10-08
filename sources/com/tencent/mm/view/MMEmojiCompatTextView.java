package com.tencent.mm.view;

import android.content.Context;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000f\u00a2\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u001f\u0010\n\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0016\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016J\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/view/MMEmojiCompatTextView;", "Landroid/widget/TextView;", "Lu05/b;", "getEmojiTextViewProcessor", "", "getSizePx", "", "Landroid/text/InputFilter;", "filters", "Loh5/f0;", "setFilters", "([Landroid/text/InputFilter;)V", "", "allCaps", "setAllCaps", "", "emojiTextProcessType", "setEmojiTextProcessType", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class MMEmojiCompatTextView extends TextView {

    /* renamed from: d, reason: collision with root package name */
    public u05.b f200010d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MMEmojiCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    private final u05.b getEmojiTextViewProcessor() {
        if (this.f200010d == null) {
            float sizePx = getSizePx();
            Context context = getContext();
            o.f(context, "getContext(...)");
            this.f200010d = new u05.b(this, sizePx, context);
        }
        u05.b bVar = this.f200010d;
        o.e(bVar, "null cannot be cast to non-null type com.tencent.mm.ui.emoji.replace.EmojiTextProcessor");
        return bVar;
    }

    private final float getSizePx() {
        return (getTextSize() * is4.a.q(getContext())) / is4.a.g(getContext());
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z16) {
        super.setAllCaps(z16);
        u05.b emojiTextViewProcessor = getEmojiTextViewProcessor();
        if (!z16) {
            emojiTextViewProcessor.getClass();
            return;
        }
        TextView textView = emojiTextViewProcessor.f368919a;
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (transformationMethod == null || (transformationMethod instanceof PasswordTransformationMethod)) {
            return;
        }
        u05.c cVar = transformationMethod instanceof u05.c ? (u05.c) transformationMethod : null;
        if (cVar == null) {
            cVar = new u05.c(transformationMethod, emojiTextViewProcessor.f368920b, emojiTextViewProcessor.f368921c);
        }
        textView.setTransformationMethod(cVar);
    }

    public final void setEmojiTextProcessType(int i16) {
        InputFilter[] filters = getEmojiTextViewProcessor().f368919a.getFilters();
        o.d(filters);
        for (InputFilter inputFilter : filters) {
            if (inputFilter instanceof u05.a) {
                u05.a aVar = (u05.a) inputFilter;
                aVar.f368917e = i16;
                aVar.f368918f = true;
                return;
            }
        }
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] filters) {
        o.g(filters, "filters");
        u05.b emojiTextViewProcessor = getEmojiTextViewProcessor();
        emojiTextViewProcessor.getClass();
        int length = filters.length;
        int length2 = filters.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length2) {
                InputFilter[] inputFilterArr = new InputFilter[filters.length + 1];
                System.arraycopy(filters, 0, inputFilterArr, 0, length);
                inputFilterArr[length] = emojiTextViewProcessor.f368922d;
                filters = inputFilterArr;
                break;
            }
            if (filters[i16] instanceof u05.a) {
                break;
            } else {
                i16++;
            }
        }
        super.setFilters(filters);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMEmojiCompatTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
