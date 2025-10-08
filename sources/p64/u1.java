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
public final class u1 extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f325466d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x1 f325467e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f325468f;

    public u1(i1 i1Var, x1 x1Var, View.OnClickListener onClickListener) {
        this.f325466d = i1Var;
        this.f325467e = x1Var;
        this.f325468f = onClickListener;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/util/TextViewSuffixWrapper$textWrapper$1$1$1$1$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        if (widget instanceof TextView) {
            ((TextView) widget).setHighlightColor(a3.f181964e.getColor(R.color.transparent));
        }
        this.f325468f.onClick(widget);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/util/TextViewSuffixWrapper$textWrapper$1$1$1$1$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        int iA;
        kotlin.jvm.internal.o.g(ds5, "ds");
        super.updateDrawState(ds5);
        ds5.setUnderlineText(false);
        Integer num = this.f325466d.f325349c;
        if (num != null) {
            iA = num.intValue();
        } else {
            x1 x1Var = this.f325467e;
            Resources resources = x1Var.f325480a.getResources();
            Resources.Theme theme = x1Var.f325480a.getContext().getTheme();
            ThreadLocal threadLocal = w3.q.f388726a;
            iA = w3.m.a(resources, com.tencent.mm.R.color.BW_100_Alpha_0_6, theme);
        }
        ds5.setColor(iA);
    }
}
