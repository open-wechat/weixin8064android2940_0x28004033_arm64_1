package sz3;

import android.graphics.Paint;
import android.text.SpannedString;
import android.text.style.LineHeightSpan;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import o04.d;

/* loaded from: classes4.dex */
public class a implements LineHeightSpan {

    /* renamed from: d, reason: collision with root package name */
    public final int f360013d;

    public a(int i16) {
        this.f360013d = i16;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i16, int i17, int i18, int i19, Paint.FontMetricsInt fontMetricsInt) {
        d[] dVarArr;
        SnsMethodCalculate.markStartTimeMs("chooseHeight", "com.tencent.mm.plugin.sns.ui.improve.view.fix.ExcludeInnerLineSpaceSpan");
        int i26 = fontMetricsInt.descent - fontMetricsInt.ascent;
        if (i26 <= 0) {
            SnsMethodCalculate.markEndTimeMs("chooseHeight", "com.tencent.mm.plugin.sns.ui.improve.view.fix.ExcludeInnerLineSpaceSpan");
            return;
        }
        if (!(charSequence instanceof SpannedString) || (dVarArr = (d[]) ((SpannedString) charSequence).getSpans(i16, i17, d.class)) == null || dVarArr.length <= 0) {
            int i27 = this.f360013d;
            int iRound = Math.round(fontMetricsInt.descent * ((i27 * 1.0f) / i26));
            fontMetricsInt.descent = iRound;
            fontMetricsInt.ascent = iRound - i27;
            SnsMethodCalculate.markEndTimeMs("chooseHeight", "com.tencent.mm.plugin.sns.ui.improve.view.fix.ExcludeInnerLineSpaceSpan");
            return;
        }
        d dVar = dVarArr[0];
        dVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getCommentSpecialType", "com.tencent.mm.plugin.sns.ui.view.VerticalAlignAlphaImageSpan");
        boolean z16 = dVar.f315874e;
        SnsMethodCalculate.markEndTimeMs("getCommentSpecialType", "com.tencent.mm.plugin.sns.ui.view.VerticalAlignAlphaImageSpan");
        if (z16 && i16 != 0) {
            int iB = is4.a.b(a3.f181960a, 4);
            fontMetricsInt.ascent += iB;
            fontMetricsInt.descent += iB;
        }
        SnsMethodCalculate.markEndTimeMs("chooseHeight", "com.tencent.mm.plugin.sns.ui.improve.view.fix.ExcludeInnerLineSpaceSpan");
    }
}
