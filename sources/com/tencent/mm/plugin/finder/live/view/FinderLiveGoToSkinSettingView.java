package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveGoToSkinSettingView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveGoToSkinSettingView extends LinearLayout {

    /* renamed from: d */
    public final View f109597d;

    /* renamed from: e */
    public final View f109598e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveGoToSkinSettingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = View.inflate(getContext(), R.layout.asg, this);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f109597d = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.lqe);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f109598e = viewFindViewById;
        setVisibility(8);
    }

    public final void a(com.tencent.mm.plugin.finder.live.plugin.i plugin, di5.a clickEvent) {
        kotlin.jvm.internal.o.g(plugin, "plugin");
        kotlin.jvm.internal.o.g(clickEvent, "clickEvent");
        if (plugin instanceof com.tencent.mm.plugin.finder.live.plugin.t4) {
            setVisibility(0);
            xc2.e eVar = xc2.e.f422337a;
            Object context = getContext();
            xc2.e.l(eVar, context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null, "anchor_live_skin_seg", this.f109598e, null, null, 16, null);
            setOnClickListener(new h7(clickEvent));
        }
    }
}
