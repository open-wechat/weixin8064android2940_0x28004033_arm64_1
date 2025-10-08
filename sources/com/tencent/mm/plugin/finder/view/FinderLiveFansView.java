package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b\u000b\u0010\fB#\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\u0003\u00a2\u0006\u0004\b\u000b\u0010\u000eJ\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderLiveFansView;", "Landroid/widget/FrameLayout;", "", "", "fansLevel", "Loh5/f0;", "setFansLevel", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveFansView extends FrameLayout implements r75.a0 {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f123400d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f123401e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFansView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.aqq, (ViewGroup) this, true);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.ecy);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f123400d = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.ecz);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f123401e = (TextView) viewFindViewById2;
    }

    public final void setFansLevel(int i16) {
        ImageView imageView = this.f123400d;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("fansLevelIcons");
            throw null;
        }
        imageView.setImageResource(0);
        TextView textView = this.f123401e;
        if (textView != null) {
            textView.setText(String.valueOf(i16));
        } else {
            kotlin.jvm.internal.o.o("fansLevelTv");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFansView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.aqq, (ViewGroup) this, true);
    }
}
