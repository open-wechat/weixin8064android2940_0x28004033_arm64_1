package cp0;

import android.view.View;
import com.tencent.maas.base.MJID;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline.TimelineAdapterInnerContainer;

/* loaded from: classes12.dex */
public final class a5 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final oq0.n f204722d;

    /* renamed from: e, reason: collision with root package name */
    public final TimelineAdapterInnerContainer f204723e;

    /* renamed from: f, reason: collision with root package name */
    public MJID f204724f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f5 f204725g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(f5 f5Var, View view, oq0.n thumbnailProviderManager) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(thumbnailProviderManager, "thumbnailProviderManager");
        this.f204725g = f5Var;
        this.f204722d = thumbnailProviderManager;
        View viewFindViewById = this.itemView.findViewById(R.id.qao);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f204723e = (TimelineAdapterInnerContainer) viewFindViewById;
    }
}
