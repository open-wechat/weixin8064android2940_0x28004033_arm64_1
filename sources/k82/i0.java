package k82;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f287170a;

    /* renamed from: b, reason: collision with root package name */
    public final ViewGroup f287171b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f287172c;

    /* renamed from: d, reason: collision with root package name */
    public final View f287173d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f287174e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f287175f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f287176g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f287177h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f287178i;

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f287179j;

    public i0(Context context, ViewGroup parentRoot, com.tencent.mm.plugin.finder.live.plugin.i plugin, di5.a aVar, int i16, kotlin.jvm.internal.i iVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parentRoot, "parentRoot");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f287170a = context;
        this.f287171b = parentRoot;
        this.f287172c = plugin;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.diw, (ViewGroup) null);
        this.f287173d = viewInflate;
        this.f287174e = (ImageView) viewInflate.findViewById(R.id.a4f);
        this.f287175f = oh5.h.a(new a0(this));
        this.f287176g = oh5.h.a(new z(this));
        this.f287177h = oh5.h.a(new c0(this));
        this.f287178i = oh5.h.a(new b0(this));
        this.f287179j = oh5.h.a(new y(this));
    }

    public final View a() {
        return (View) ((oh5.n) this.f287175f).getValue();
    }

    public final void b() {
        View view = this.f287173d;
        if (view.getVisibility() == 0) {
            View view2 = this.f287173d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/gift/widget/GiftPkSelectPanelWidget", "hideWidget", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/gift/widget/GiftPkSelectPanelWidget", "hideWidget", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f287171b.removeView(view);
        }
    }
}
