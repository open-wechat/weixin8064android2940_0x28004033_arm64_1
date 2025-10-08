package lf2;

import android.text.SpannableStringBuilder;
import com.tencent.mm.plugin.finder.member.question.view.QALikeTextView;
import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes12.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ QALikeTextView f298052d;

    public h(QALikeTextView qALikeTextView) {
        this.f298052d = qALikeTextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = QALikeTextView.f114437r;
        QALikeTextView qALikeTextView = this.f298052d;
        if (qALikeTextView.getLineCount() <= qALikeTextView.maxLine || qALikeTextView.f114438g) {
            return;
        }
        CharSequence charSequenceSubSequence = qALikeTextView.oriText.subSequence(0, qALikeTextView.getLayout().getLineVisibleEnd(qALikeTextView.maxLine - 1));
        int I = n0.I(charSequenceSubSequence.toString(), ",", 0, false, 6, null);
        int iM = n0.M(charSequenceSubSequence.toString(), ",", 0, false, 6, null);
        if (I == -1) {
            SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder(qALikeTextView.oriText.subSequence(0, n0.I(qALikeTextView.oriText.toString(), ",", 0, false, 6, null))).append((CharSequence) ",").append(qALikeTextView.endText);
            o.f(spannableStringBuilderAppend, "append(...)");
            qALikeTextView.resultText = spannableStringBuilderAppend;
            qALikeTextView.setText(spannableStringBuilderAppend);
            qALikeTextView.f114438g = true;
            return;
        }
        qALikeTextView.endTextView.setText(qALikeTextView.endText);
        qALikeTextView.endTextView.setTextSize(qALikeTextView.getTextSize());
        qALikeTextView.nameTextView.setTextSize(qALikeTextView.getTextSize());
        float fMeasureText = qALikeTextView.endTextView.getPaint().measureText(qALikeTextView.endText.toString());
        while (iM > I) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceSubSequence.subSequence(iM + 1, charSequenceSubSequence.length()));
            qALikeTextView.nameTextView.setText(spannableStringBuilder);
            if (qALikeTextView.nameTextView.getPaint().measureText(spannableStringBuilder.toString()) > fMeasureText) {
                break;
            } else {
                iM--;
            }
        }
        SpannableStringBuilder spannableStringBuilderAppend2 = new SpannableStringBuilder(qALikeTextView.oriText.subSequence(0, iM)).append((CharSequence) ",").append(qALikeTextView.endText);
        o.f(spannableStringBuilderAppend2, "append(...)");
        qALikeTextView.resultText = spannableStringBuilderAppend2;
        qALikeTextView.setText(spannableStringBuilderAppend2);
        qALikeTextView.f114438g = true;
    }
}
