package com.tencent.mm.plugin.vlog.ui.thumb;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import cc4.r0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.e;
import com.tencent.mm.plugin.mmsight.segment.f;
import com.tencent.mm.ui.ad;
import jb0.x;
import jb0.y;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.i;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\b\u0016\u0010\u0017B!\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\b\u0016\u0010\u001aJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/thumb/SegmentClipThumbSeekBarContainer;", "Landroid/widget/LinearLayout;", "Ljb0/x;", "behaviorHolder", "Loh5/f0;", "setupBehaviorHolder", "d", "Ljb0/x;", "getBehaviorHolder", "()Ljb0/x;", "setBehaviorHolder", "(Ljb0/x;)V", "Lcom/tencent/mm/plugin/mmsight/segment/e;", "h", "Loh5/g;", "getTrackViewGestureListener", "()Lcom/tencent/mm/plugin/mmsight/segment/e;", "trackViewGestureListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class SegmentClipThumbSeekBarContainer extends LinearLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public x behaviorHolder;

    /* renamed from: e, reason: collision with root package name */
    public final MediaListThumbView f165993e;

    /* renamed from: f, reason: collision with root package name */
    public final f f165994f;

    /* renamed from: g, reason: collision with root package name */
    public y f165995g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g trackViewGestureListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentClipThumbSeekBarContainer(Context context) {
        super(context);
        o.g(context, "context");
        this.trackViewGestureListener = h.b(i.f319905f, new r0(this));
        View viewInflate = ad.b(getContext()).inflate(R.layout.cjf, (ViewGroup) this, true);
        o.e(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        KeyEvent.Callback callbackFindViewById = linearLayout.findViewById(R.id.o6x);
        o.f(callbackFindViewById, "findViewById(...)");
        f fVar = (f) callbackFindViewById;
        this.f165994f = fVar;
        View viewFindViewById = linearLayout.findViewById(R.id.jee);
        o.f(viewFindViewById, "findViewById(...)");
        this.f165993e = (MediaListThumbView) viewFindViewById;
        fVar.setSegmentThumbBarTouchListener(getTrackViewGestureListener());
    }

    private final e getTrackViewGestureListener() {
        return (e) this.trackViewGestureListener.getValue();
    }

    public final x getBehaviorHolder() {
        return this.behaviorHolder;
    }

    public final void setBehaviorHolder(x xVar) {
        this.behaviorHolder = xVar;
    }

    public final void setupBehaviorHolder(x behaviorHolder) {
        o.g(behaviorHolder, "behaviorHolder");
        this.behaviorHolder = behaviorHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentClipThumbSeekBarContainer(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.trackViewGestureListener = h.b(i.f319905f, new r0(this));
        View viewInflate = ad.b(getContext()).inflate(R.layout.cjf, (ViewGroup) this, true);
        o.e(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        KeyEvent.Callback callbackFindViewById = linearLayout.findViewById(R.id.o6x);
        o.f(callbackFindViewById, "findViewById(...)");
        f fVar = (f) callbackFindViewById;
        this.f165994f = fVar;
        View viewFindViewById = linearLayout.findViewById(R.id.jee);
        o.f(viewFindViewById, "findViewById(...)");
        this.f165993e = (MediaListThumbView) viewFindViewById;
        fVar.setSegmentThumbBarTouchListener(getTrackViewGestureListener());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentClipThumbSeekBarContainer(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.trackViewGestureListener = h.b(i.f319905f, new r0(this));
        View viewInflate = ad.b(getContext()).inflate(R.layout.cjf, (ViewGroup) this, true);
        o.e(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        KeyEvent.Callback callbackFindViewById = linearLayout.findViewById(R.id.o6x);
        o.f(callbackFindViewById, "findViewById(...)");
        f fVar = (f) callbackFindViewById;
        this.f165994f = fVar;
        View viewFindViewById = linearLayout.findViewById(R.id.jee);
        o.f(viewFindViewById, "findViewById(...)");
        this.f165993e = (MediaListThumbView) viewFindViewById;
        fVar.setSegmentThumbBarTouchListener(getTrackViewGestureListener());
    }
}
