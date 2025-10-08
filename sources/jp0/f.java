package jp0;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.layout.OffsetRange;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline.TimelineAdapterInnerContainer;

/* loaded from: classes12.dex */
public final class f extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f281653d;

    /* renamed from: e, reason: collision with root package name */
    public MJID f281654e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f281655f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        this.f281655f = hVar;
        this.f281653d = oh5.h.a(new e(this));
    }

    public final TimelineAdapterInnerContainer h() {
        Object value = ((oh5.n) this.f281653d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TimelineAdapterInnerContainer) value;
    }

    public final void i(double d16) {
        h().post(new c(this, d16));
    }

    public final void j(double d16, OffsetRange offset) {
        kotlin.jvm.internal.o.g(offset, "offset");
        h().post(new d(this, d16, offset));
    }

    public final void k(Rect cachedFrame) {
        kotlin.jvm.internal.o.g(cachedFrame, "cachedFrame");
        View itemView = this.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.width = cachedFrame.width();
        layoutParams.height = cachedFrame.height();
        itemView.setLayoutParams(layoutParams);
        h();
    }
}
