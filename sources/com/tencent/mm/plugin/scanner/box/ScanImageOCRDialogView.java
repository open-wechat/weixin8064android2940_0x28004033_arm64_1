package com.tencent.mm.plugin.scanner.box;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\t\u0010\nB#\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u00a2\u0006\u0004\b\t\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/plugin/scanner/box/ScanImageOCRDialogView;", "Lcom/tencent/mm/plugin/scanner/box/BaseBoxDialogView;", "", "getLayoutId", "getCloseLayoutHeight", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-scan_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class ScanImageOCRDialogView extends BaseBoxDialogView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScanImageOCRDialogView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.scanner.box.BaseBoxDialogView
    public View d(View root) {
        o.g(root, "root");
        View viewFindViewById = root.findViewById(R.id.bzg);
        o.f(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    @Override // com.tencent.mm.plugin.scanner.box.BaseBoxDialogView
    public int getCloseLayoutHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.a96);
    }

    @Override // com.tencent.mm.plugin.scanner.box.BaseBoxDialogView
    public int getLayoutId() {
        return R.layout.bov;
    }

    @Override // com.tencent.mm.plugin.scanner.box.BaseBoxDialogView
    public void h(View view) {
        o.g(view, "view");
        oj.o0(((TextView) view.findViewById(R.id.czu)).getPaint(), 0.8f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanImageOCRDialogView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
