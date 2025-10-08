package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorActiveDetailWidget;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "com/tencent/mm/plugin/finder/live/widget/zy", "com/tencent/mm/plugin/finder/live/widget/az", "com/tencent/mm/plugin/finder/live/widget/cz", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveVisitorActiveDetailWidget extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f111184d;

    /* renamed from: e, reason: collision with root package name */
    public final View f111185e;

    /* renamed from: f, reason: collision with root package name */
    public final View f111186f;

    /* renamed from: g, reason: collision with root package name */
    public final LinearLayout f111187g;

    /* renamed from: h, reason: collision with root package name */
    public final cz f111188h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveVisitorActiveDetailWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f111184d = "VisitorActiveDetailWidget";
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.e4q, this);
        this.f111185e = viewInflate;
        this.f111186f = viewInflate.findViewById(R.id.imc);
        this.f111187g = (LinearLayout) viewInflate.findViewById(R.id.u58);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) viewInflate.findViewById(R.id.u59);
        cz czVar = new cz(this);
        this.f111188h = czVar;
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(viewInflate.getContext()));
        wxRecyclerView.setAdapter(czVar);
        wxRecyclerView.N(new zy(this, (int) (4 * wxRecyclerView.getContext().getResources().getDisplayMetrics().density)));
    }
}
