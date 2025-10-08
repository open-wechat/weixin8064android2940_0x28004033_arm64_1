package p62;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes3.dex */
public final class r1 extends androidx.viewpager.widget.a {

    /* renamed from: d, reason: collision with root package name */
    public final List f325096d;

    public r1(List tabs) {
        kotlin.jvm.internal.o.g(tabs, "tabs");
        this.f325096d = tabs;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup container, int i16, Object any) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(any, "any");
        container.removeView((View) any);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f325096d.size();
    }

    @Override // androidx.viewpager.widget.a
    public CharSequence getPageTitle(int i16) throws Resources.NotFoundException {
        List list = this.f325096d;
        int iOrdinal = ((u1) list.get(i16)).getType().ordinal();
        if (iOrdinal == 0) {
            String string = ((u1) list.get(i16)).getContext().getResources().getString(R.string.lqp);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        if (iOrdinal == 1) {
            String string2 = ((u1) list.get(i16)).getContext().getResources().getString(R.string.lqr);
            kotlin.jvm.internal.o.d(string2);
            return string2;
        }
        if (iOrdinal != 2) {
            return "";
        }
        String string3 = ((u1) list.get(i16)).getContext().getResources().getString(R.string.lqq);
        kotlin.jvm.internal.o.d(string3);
        return string3;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup container, int i16) {
        kotlin.jvm.internal.o.g(container, "container");
        u1 u1Var = (u1) this.f325096d.get(i16);
        container.addView(u1Var);
        return u1Var;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object any) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(any, "any");
        return kotlin.jvm.internal.o.b(view, any);
    }
}
