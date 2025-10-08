package f62;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.plugin.finder.live.box.viewpager.FinderLiveBoxConstraintLayout;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class f extends androidx.viewpager.widget.a {

    /* renamed from: d */
    public final ArrayList f226090d;

    /* renamed from: e */
    public int f226091e;

    public f(ArrayList plugins, int i16) {
        o.g(plugins, "plugins");
        this.f226090d = plugins;
        this.f226091e = i16;
    }

    public final void a() {
        for (c62.a aVar : this.f226090d) {
            if (aVar.f19814g instanceof vf) {
                aVar.W();
            }
        }
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup container, int i16, Object object) {
        o.g(container, "container");
        o.g(object, "object");
        m2.j("LiveViewPagerPluginAdap", "destroyItem pos:" + i16, null);
        container.removeView((View) object);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f226090d.size();
    }

    @Override // androidx.viewpager.widget.a
    public int getItemPosition(Object object) {
        o.g(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup container, int i16) {
        o.g(container, "container");
        m2.j("LiveViewPagerPluginAdap", "instantiateItem pos:" + i16 + " maxHeight: " + this.f226091e, null);
        ArrayList arrayList = this.f226090d;
        View viewW = ((c62.a) arrayList.get(i16)).W();
        if (viewW.getParent() != null) {
            m2.j("LiveViewPagerPluginAdap", "instantiateItem removeView " + viewW.getClass().getCanonicalName(), null);
            ViewParent parent = viewW.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(viewW);
            }
        }
        ((c62.a) arrayList.get(i16)).v(this.f226091e);
        if (viewW instanceof FinderLiveBoxConstraintLayout) {
            container.addView(viewW);
            return viewW;
        }
        Context context = container.getContext();
        o.f(context, "getContext(...)");
        FinderLiveBoxConstraintLayout finderLiveBoxConstraintLayout = new FinderLiveBoxConstraintLayout(context);
        finderLiveBoxConstraintLayout.setTag("LiveViewPagerPluginAdap");
        ViewParent parent2 = viewW.getParent();
        ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup2 != null) {
            viewGroup2.removeView(viewW);
        }
        finderLiveBoxConstraintLayout.addView(viewW, new ConstraintLayout.LayoutParams(-1, -1));
        if (viewW.getId() == -1) {
            viewW.setId(View.generateViewId());
        }
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.c(finderLiveBoxConstraintLayout);
        cVar.d(viewW.getId(), 1, 0, 1);
        cVar.d(viewW.getId(), 2, 0, 2);
        cVar.d(viewW.getId(), 4, 0, 4);
        cVar.a(finderLiveBoxConstraintLayout);
        finderLiveBoxConstraintLayout.setConstraintSet(null);
        container.addView(finderLiveBoxConstraintLayout);
        ViewParent parent3 = viewW.getParent();
        o.e(parent3, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) parent3;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object object) {
        o.g(view, "view");
        o.g(object, "object");
        return o.b(view, object);
    }
}
