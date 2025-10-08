package p64;

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.List;

/* loaded from: classes10.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ x1 f325473d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(x1 x1Var) {
        super(3);
        this.f325473d = x1Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        String text = (String) obj;
        CharSequence suffix = (CharSequence) obj2;
        int iIntValue = ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(suffix, "suffix");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
        x1 x1Var = this.f325473d;
        for (i1 i1Var : (List) ((oh5.n) x1Var.f325503x).getValue()) {
            int i16 = i1Var.f325347a + iIntValue;
            int i17 = i1Var.f325348b + iIntValue;
            View.OnClickListener onClickListener = i1Var.f325350d;
            if (onClickListener != null) {
                spannableStringBuilder.setSpan(new u1(i1Var, x1Var, onClickListener), i16, i17, 33);
                x1Var.f325480a.setMovementMethod(x1Var.f325500u);
            }
        }
        return spannableStringBuilder;
    }
}
