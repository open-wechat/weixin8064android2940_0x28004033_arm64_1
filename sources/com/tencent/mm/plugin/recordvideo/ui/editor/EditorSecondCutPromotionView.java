package com.tencent.mm.plugin.recordvideo.ui.editor;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.gk;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/EditorSecondCutPromotionView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class EditorSecondCutPromotionView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f146774d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EditorSecondCutPromotionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorSecondCutPromotionView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        ad.b(context).inflate(R.layout.dq8, this);
        View viewFindViewById = findViewById(R.id.f43035s43);
        o.f(viewFindViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = linearLayout.findViewById(R.id.f43033s41);
        o.f(viewFindViewById2, "findViewById(...)");
        ((ImageView) viewFindViewById2).setImageDrawable(gk.e(context, R.raw.icons_outlined_miaojian, -1));
        View viewFindViewById3 = linearLayout.findViewById(R.id.f43036s44);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f146774d = (TextView) viewFindViewById3;
        View viewFindViewById4 = linearLayout.findViewById(R.id.f43034s42);
        o.f(viewFindViewById4, "findViewById(...)");
        ((ImageView) viewFindViewById4).setImageDrawable(gk.e(context, R.raw.arrow_regular_right, -1));
    }
}
