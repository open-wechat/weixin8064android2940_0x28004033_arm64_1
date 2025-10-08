package com.tencent.mm.live.core.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB%\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\n\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/live/core/view/FinderLiveSurfaceView;", "Landroid/view/SurfaceView;", "", "alpha", "Loh5/f0;", "setAlpha", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveSurfaceView extends SurfaceView {
    public FinderLiveSurfaceView(Context context) {
        super(context);
        setId(R.id.r8u);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
    }

    public final void a(int i16, int i17) {
        StringBuilder sb6 = new StringBuilder("[makeSureWidthHeight] width=");
        sb6.append(i16);
        sb6.append(" height=");
        sb6.append(i17);
        sb6.append(" hash=");
        ViewParent parent = getParent();
        sb6.append(parent != null ? Integer.valueOf(parent.hashCode()) : null);
        m2.j("FinderLiveSurfaceView", sb6.toString(), null);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(i16, i17);
        }
        if ((getAlpha() == 1.0f) && layoutParams.height == i17 && layoutParams.width == i16) {
            return;
        }
        layoutParams.height = i17;
        layoutParams.width = i16;
        setAlpha(1.0f);
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        StringBuilder sb6 = new StringBuilder("[onLayout] changed=");
        sb6.append(z16);
        sb6.append(" width=");
        sb6.append(i18 - i16);
        sb6.append(" height=");
        sb6.append(i19 - i17);
        sb6.append(" hash=");
        ViewParent parent = getParent();
        sb6.append(parent != null ? Integer.valueOf(parent.hashCode()) : null);
        m2.j("FinderLiveSurfaceView", sb6.toString(), null);
    }

    @Override // android.view.SurfaceView, android.view.View
    public void setAlpha(float f16) {
        super.setAlpha(f16);
        StringBuilder sb6 = new StringBuilder("[setAlpha] alpha=");
        sb6.append(f16);
        sb6.append(" hash=");
        ViewParent parent = getParent();
        sb6.append(parent != null ? Integer.valueOf(parent.hashCode()) : null);
        m2.j("FinderLiveSurfaceView", sb6.toString(), null);
    }

    public FinderLiveSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setId(R.id.r8u);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
    }

    public FinderLiveSurfaceView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        setId(R.id.r8u);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
    }
}
