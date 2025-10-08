package p64;

import android.R;
import android.content.res.Resources;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class m1 extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ x1 f325387d;

    public m1(x1 x1Var) {
        this.f325387d = x1Var;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/util/TextViewSuffixWrapper$createExpandContent$1$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        if (widget instanceof TextView) {
            ((TextView) widget).setHighlightColor(a3.f181964e.getColor(R.color.transparent));
        }
        View.OnClickListener onClickListener = this.f325387d.f325489j;
        if (onClickListener != null) {
            onClickListener.onClick(widget);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/util/TextViewSuffixWrapper$createExpandContent$1$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        super.updateDrawState(ds5);
        x1 x1Var = this.f325387d;
        Integer num = x1Var.f325488i;
        if (num != null) {
            num.intValue();
            Resources resources = x1Var.f325480a.getResources();
            Integer num2 = x1Var.f325488i;
            kotlin.jvm.internal.o.d(num2);
            int iIntValue = num2.intValue();
            Resources.Theme theme = x1Var.f325480a.getContext().getTheme();
            ThreadLocal threadLocal = w3.q.f388726a;
            ds5.setColor(w3.m.a(resources, iIntValue, theme));
            ds5.setUnderlineText(false);
        }
    }
}
