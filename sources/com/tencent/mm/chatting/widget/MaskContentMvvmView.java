package com.tencent.mm.chatting.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import jn.b;
import jn.d;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ku0.a;
import oh5.g;
import oh5.h;
import oh5.n;
import yw0.p;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010\b\u001a\u00020\u00038BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\r\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u0005\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0005\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0015\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0005\u001a\u0004\b\u0014\u0010\f\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/mm/chatting/widget/MaskContentMvvmView;", "Lcom/tencent/mm/mvvm/MvvmView;", "Lku0/a;", "Landroid/widget/TextView;", "f", "Loh5/g;", "getTextView", "()Landroid/widget/TextView;", "textView", "Landroid/view/View;", "g", "getMask", "()Landroid/view/View;", "mask", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "h", "getIcon", "()Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "icon", "i", "getContentLl", "contentLl", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "def", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "feature-chatting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class MaskContentMvvmView extends MvvmView<a> {

    /* renamed from: f, reason: from kotlin metadata */
    public final g textView;

    /* renamed from: g, reason: from kotlin metadata */
    public final g mask;

    /* renamed from: h, reason: from kotlin metadata */
    public final g icon;

    /* renamed from: i, reason: from kotlin metadata */
    public final g contentLl;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaskContentMvvmView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    private final View getContentLl() {
        Object value = ((n) this.contentLl).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final WeImageView getIcon() {
        Object value = ((n) this.icon).getValue();
        o.f(value, "getValue(...)");
        return (WeImageView) value;
    }

    private final View getMask() {
        Object value = ((n) this.mask).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final TextView getTextView() {
        Object value = ((n) this.textView).getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public View a(Context context) {
        o.g(context, "context");
        return ad.b(context).inflate(R.layout.e09, (ViewGroup) this, true);
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public void c(p pVar, p pVar2) {
        a aVar = (a) pVar2;
        if (aVar == null) {
            return;
        }
        String str = aVar.f294045d;
        if (str != null) {
            getTextView().setText(str);
        }
        if (!(aVar.f294046e == 0.0f)) {
            getTextView().setTextSize(0, aVar.f294046e);
        }
        if (aVar.f294047f != 0) {
            ViewGroup.LayoutParams layoutParams = getContentLl().getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.rightMargin = aVar.f294047f;
            }
        }
        if (aVar.f294048g != 0) {
            ViewGroup.LayoutParams layoutParams2 = getContentLl().getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.bottomMargin = aVar.f294048g;
            }
        }
        if (aVar.f294049h != 0) {
            getMask().getLayoutParams().height = aVar.f294049h;
        }
        WeImageView icon = getIcon();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(icon, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iIntValue = ((Integer) arrayList.get(0)).intValue();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(iIntValue));
        Collections.reverse(arrayList2);
        ie0.a.d(icon, arrayList2.toArray(), "com/tencent/mm/chatting/widget/MaskContentMvvmView", "onUpdateViewModel", "(Lcom/tencent/mm/modelchatting/basiswidget/MaskContentViewModel;Lcom/tencent/mm/modelchatting/basiswidget/MaskContentViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        icon.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(icon, "com/tencent/mm/chatting/widget/MaskContentMvvmView", "onUpdateViewModel", "(Lcom/tencent/mm/modelchatting/basiswidget/MaskContentViewModel;Lcom/tencent/mm/modelchatting/basiswidget/MaskContentViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.f(icon, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getContentLl().setLayoutParams(getContentLl().getLayoutParams());
        getMask().setLayoutParams(getMask().getLayoutParams());
    }

    public /* synthetic */ MaskContentMvvmView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaskContentMvvmView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.textView = h.a(new d(this));
        this.mask = h.a(new jn.c(this));
        this.icon = h.a(new b(this));
        this.contentLl = h.a(new jn.a(this));
    }
}
