package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMSingelLinePanel;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0006B\u001b\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013B#\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0012\u0010\u0015J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveLocSingleTagLayout;", "Lcom/tencent/mm/ui/base/MMSingelLinePanel;", "", gl.d4.COL_ID, "Loh5/f0;", "setTagView", "Lcom/tencent/mm/plugin/finder/live/widget/xl;", ExifInterface.LONGITUDE_WEST, "Lcom/tencent/mm/plugin/finder/live/widget/xl;", "getOnTagClickListener", "()Lcom/tencent/mm/plugin/finder/live/widget/xl;", "setOnTagClickListener", "(Lcom/tencent/mm/plugin/finder/live/widget/xl;)V", "onTagClickListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveLocSingleTagLayout extends MMSingelLinePanel {
    public Integer V;

    /* renamed from: W, reason: from kotlin metadata */
    public xl onTagClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveLocSingleTagLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // com.tencent.mm.ui.base.MMSingelLinePanel, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public final xl getOnTagClickListener() {
        return this.onTagClickListener;
    }

    @Override // com.tencent.mm.ui.base.MMTagPanel
    public TextView j() {
        Integer num = this.V;
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(num != null ? num.intValue() : R.layout.e5a, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        return (TextView) viewInflate;
    }

    public final void setOnTagClickListener(xl xlVar) {
        this.onTagClickListener = xlVar;
    }

    public final void setTagView(int i16) {
        this.V = Integer.valueOf(i16);
    }

    @Override // com.tencent.mm.ui.base.MMTagPanel
    public void u(TextView textView, boolean z16, boolean z17) {
        if (textView != null) {
            textView.setOnClickListener(new yl(this));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveLocSingleTagLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
