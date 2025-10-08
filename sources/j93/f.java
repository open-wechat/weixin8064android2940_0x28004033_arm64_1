package j93;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class f extends androidx.viewpager.widget.a {

    /* renamed from: d */
    public final View f278679d;

    /* renamed from: e */
    public final View f278680e;

    public f(i iVar, View multiTaskView, View launcherView) {
        o.g(multiTaskView, "multiTaskView");
        o.g(launcherView, "launcherView");
        this.f278679d = multiTaskView;
        this.f278680e = launcherView;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup container, int i16, Object object) {
        o.g(container, "container");
        o.g(object, "object");
        container.removeView((View) object);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return 2;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup container, int i16) {
        o.g(container, "container");
        View view = i16 == 0 ? this.f278679d : this.f278680e;
        container.removeView(view);
        container.addView(view);
        return view;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        o.g(view, "view");
        o.g(obj, "obj");
        return o.b(view, obj);
    }
}
