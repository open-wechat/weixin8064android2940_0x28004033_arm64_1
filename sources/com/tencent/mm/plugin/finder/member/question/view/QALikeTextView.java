package com.tencent.mm.plugin.finder.member.question.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lf2.h;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010+\u001a\u00020*\u0012\b\u0010-\u001a\u0004\u0018\u00010,\u00a2\u0006\u0004\b.\u0010/B#\b\u0016\u0012\u0006\u0010+\u001a\u00020*\u0012\b\u0010-\u001a\u0004\u0018\u00010,\u0012\u0006\u00100\u001a\u00020\u000f\u00a2\u0006\u0004\b.\u00101J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0006R\"\u0010\u000e\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0019\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0005\u0010\rR\"\u0010\u001d\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\rR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010)\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$\u00a8\u00062"}, d2 = {"Lcom/tencent/mm/plugin/finder/member/question/view/QALikeTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "", MimeTypes.BASE_TYPE_TEXT, "Loh5/f0;", "setEndText", "", "setOrinText", "h", "Ljava/lang/CharSequence;", "getOriText", "()Ljava/lang/CharSequence;", "setOriText", "(Ljava/lang/CharSequence;)V", "oriText", "", "i", "I", "getMaxLine", "()I", "setMaxLine", "(I)V", "maxLine", "m", "getEndText", "endText", "n", "getResultText", "setResultText", "resultText", "Landroid/widget/TextView;", "o", "Landroid/widget/TextView;", "getEndTextView", "()Landroid/widget/TextView;", "setEndTextView", "(Landroid/widget/TextView;)V", "endTextView", "p", "getNameTextView", "setNameTextView", "nameTextView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class QALikeTextView extends AppCompatTextView {

    /* renamed from: r */
    public static final /* synthetic */ int f114437r = 0;

    /* renamed from: g */
    public boolean f114438g;

    /* renamed from: h, reason: from kotlin metadata */
    public CharSequence oriText;

    /* renamed from: i, reason: from kotlin metadata */
    public int maxLine;

    /* renamed from: m, reason: from kotlin metadata */
    public CharSequence endText;

    /* renamed from: n, reason: from kotlin metadata */
    public CharSequence resultText;

    /* renamed from: o, reason: from kotlin metadata */
    public TextView endTextView;

    /* renamed from: p, reason: from kotlin metadata */
    public TextView nameTextView;

    /* renamed from: q */
    public final Runnable f114445q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QALikeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.oriText = "";
        this.maxLine = 3;
        this.endText = "";
        this.resultText = "";
        this.f114445q = new h(this);
        this.endTextView = new TextView(context);
        this.nameTextView = new TextView(context);
    }

    public final CharSequence getEndText() {
        return this.endText;
    }

    public final TextView getEndTextView() {
        return this.endTextView;
    }

    public final int getMaxLine() {
        return this.maxLine;
    }

    public final TextView getNameTextView() {
        return this.nameTextView;
    }

    public final CharSequence getOriText() {
        return this.oriText;
    }

    public final CharSequence getResultText() {
        return this.resultText;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        post(this.f114445q);
    }

    public final void setEndText(CharSequence charSequence) {
        o.g(charSequence, "<set-?>");
        this.endText = charSequence;
    }

    public final void setEndTextView(TextView textView) {
        o.g(textView, "<set-?>");
        this.endTextView = textView;
    }

    public final void setMaxLine(int i16) {
        this.maxLine = i16;
    }

    public final void setNameTextView(TextView textView) {
        o.g(textView, "<set-?>");
        this.nameTextView = textView;
    }

    public final void setOriText(CharSequence charSequence) {
        o.g(charSequence, "<set-?>");
        this.oriText = charSequence;
    }

    public final void setOrinText(CharSequence text) {
        o.g(text, "text");
        if (o.b(text, this.oriText)) {
            return;
        }
        this.f114438g = false;
        this.oriText = text;
        setText(text);
    }

    public final void setResultText(CharSequence charSequence) {
        o.g(charSequence, "<set-?>");
        this.resultText = charSequence;
    }

    public final void setEndText(String text) {
        o.g(text, "text");
        if (o.b(text, this.endText)) {
            return;
        }
        this.endText = text;
        this.f114438g = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QALikeTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.oriText = "";
        this.maxLine = 3;
        this.endText = "";
        this.resultText = "";
        this.f114445q = new h(this);
        this.endTextView = new TextView(context);
        this.nameTextView = new TextView(context);
    }
}
