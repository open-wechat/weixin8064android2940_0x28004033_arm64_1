package b72;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import java.util.ArrayList;
import ph5.n0;

/* loaded from: classes3.dex */
public final class a0 extends androidx.viewpager.widget.a {

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f12862d;

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup container, int i16, Object obj) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(obj, "obj");
        if (obj instanceof View) {
            container.removeView((View) obj);
        }
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        ArrayList arrayList = this.f12862d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.viewpager.widget.a
    public int getItemPosition(Object obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        ArrayList arrayList = this.f12862d;
        if (arrayList == null) {
            return -2;
        }
        if (n0.M(arrayList, obj instanceof View ? (View) obj : null)) {
            return arrayList.indexOf(obj);
        }
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup container, int i16) {
        kotlin.jvm.internal.o.g(container, "container");
        ArrayList arrayList = this.f12862d;
        if (arrayList != null) {
            boolean z16 = false;
            if (i16 >= 0 && i16 < arrayList.size()) {
                z16 = true;
            }
            if (z16) {
                Object obj = arrayList.get(i16);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                View view = (View) obj;
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
                container.addView(view);
                return view;
            }
        }
        TextView textView = new TextView(container.getContext());
        textView.setText("Invalid position: " + i16);
        container.addView(textView);
        return textView;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(obj, "obj");
        return view == obj;
    }
}
