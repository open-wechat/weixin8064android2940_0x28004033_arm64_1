package com.tencent.mm.plugin.mmsight.segment;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.Metadata;
import kotlinx.coroutines.q2;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eB%\b\u0016\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b\r\u0010\u0011R$\u0010\b\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/mmsight/segment/SegmentClipTimeCursorView;", "Landroid/widget/LinearLayout;", "f", "Landroid/widget/LinearLayout;", "getRoot", "()Landroid/widget/LinearLayout;", "setRoot", "(Landroid/widget/LinearLayout;)V", "root", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mmsightui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class SegmentClipTimeCursorView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public q2 f140125d;

    /* renamed from: e, reason: collision with root package name */
    public final long f140126e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public LinearLayout root;

    /* renamed from: g, reason: collision with root package name */
    public TextView f140128g;

    public SegmentClipTimeCursorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final LinearLayout getRoot() {
        return this.root;
    }

    public final void setRoot(LinearLayout linearLayout) {
        this.root = linearLayout;
    }

    public SegmentClipTimeCursorView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f140126e = 1000L;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.cjg, (ViewGroup) this, true);
        LinearLayout linearLayout = viewInflate instanceof LinearLayout ? (LinearLayout) viewInflate : null;
        this.root = linearLayout;
        TextView textView = linearLayout != null ? (TextView) linearLayout.findViewById(R.id.gdo) : null;
        this.f140128g = textView instanceof TextView ? textView : null;
    }
}
