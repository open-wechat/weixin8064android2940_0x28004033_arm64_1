package com.tencent.mm.plugin.finder.live.view.finderlivelogo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import wq4.t24;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\b\u0010\tJ\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/finderlivelogo/FinderLiveLogoGroupView;", "Landroid/widget/RelativeLayout;", "Lwq4/t24;", "getShowingTask", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveLogoGroupView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final x0 f109952d;

    /* renamed from: e, reason: collision with root package name */
    public q2 f109953e;

    /* renamed from: f, reason: collision with root package name */
    public final RelativeLayout f109954f;

    /* renamed from: g, reason: collision with root package name */
    public final List f109955g;

    /* renamed from: h, reason: collision with root package name */
    public t24 f109956h;

    /* renamed from: i, reason: collision with root package name */
    public FinderLiveLogoItemView f109957i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveLogoGroupView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f109952d = y0.b();
        View viewFindViewById = View.inflate(context, R.layout.atk, this).findViewById(R.id.nyt);
        o.f(viewFindViewById, "findViewById(...)");
        this.f109954f = (RelativeLayout) viewFindViewById;
        this.f109955g = new ArrayList();
    }

    /* renamed from: getShowingTask, reason: from getter */
    public final t24 getF109956h() {
        return this.f109956h;
    }
}
