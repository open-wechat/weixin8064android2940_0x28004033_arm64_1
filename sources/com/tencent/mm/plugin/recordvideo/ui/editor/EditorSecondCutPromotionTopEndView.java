package com.tencent.mm.plugin.recordvideo.ui.editor;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/EditorSecondCutPromotionTopEndView;", "Landroid/widget/LinearLayout;", "Landroid/view/View$OnClickListener;", "clickListener", "Loh5/f0;", "setEntryClickListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class EditorSecondCutPromotionTopEndView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final EditorSecondCutPromotionView f146773d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EditorSecondCutPromotionTopEndView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    public final void setEntryClickListener(View.OnClickListener clickListener) {
        o.g(clickListener, "clickListener");
        this.f146773d.setOnClickListener(clickListener);
    }

    public /* synthetic */ EditorSecondCutPromotionTopEndView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorSecondCutPromotionTopEndView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        ad.b(context).inflate(R.layout.dq9, this);
        View viewFindViewById = findViewById(R.id.rj7);
        o.f(viewFindViewById, "findViewById(...)");
        this.f146773d = (EditorSecondCutPromotionView) viewFindViewById;
    }
}
