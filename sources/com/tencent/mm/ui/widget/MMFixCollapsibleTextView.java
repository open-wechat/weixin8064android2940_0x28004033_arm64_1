package com.tencent.mm.ui.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/ui/widget/MMFixCollapsibleTextView;", "Lcom/tencent/mm/ui/widget/MMCollapsibleTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class MMFixCollapsibleTextView extends MMCollapsibleTextView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMFixCollapsibleTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.ui.widget.MMCollapsibleTextView
    public void H() {
        super.H();
        get_contentText().j(TextUtils.TruncateAt.END, E(1.0f) + getCollapseButton().getMeasuredWidth());
    }

    @Override // com.tencent.mm.ui.widget.MMCollapsibleTextView
    public void I() {
        super.I();
        get_contentText().setEllipsize(null);
    }

    @Override // com.tencent.mm.ui.widget.MMCollapsibleTextView
    public void J(CharSequence text, boolean z16) {
        o.g(text, "text");
        if (z16) {
            G();
        }
        super.J(text, z16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMFixCollapsibleTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
