package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import com.tencent.mm.ui.widget.MMProcessBar;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderProcessBar;", "Lcom/tencent/mm/ui/widget/MMProcessBar;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FinderProcessBar extends MMProcessBar {

    /* renamed from: f, reason: collision with root package name */
    public final long f123618f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProcessBar(Context context, long j16, int i16, kotlin.jvm.internal.i iVar) {
        super(context);
        j16 = (i16 & 2) != 0 ? 500L : j16;
        kotlin.jvm.internal.o.g(context, "context");
        this.f123618f = 500L;
        this.f197942e.setDuration(500L);
        this.f123618f = j16;
    }

    @Override // com.tencent.mm.ui.widget.MMProcessBar
    public void a(float f16, float f17) {
        e();
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, f16, f17);
        this.f197942e = rotateAnimation;
        rotateAnimation.setRepeatMode(-1);
        this.f197942e.setRepeatCount(-1);
        this.f197942e.setDuration(this.f123618f);
        this.f197942e.setInterpolator(new LinearInterpolator());
        if (getVisibility() == 0) {
            d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProcessBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123618f = 500L;
        this.f197942e.setDuration(500L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProcessBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123618f = 500L;
        this.f197942e.setDuration(500L);
    }
}
