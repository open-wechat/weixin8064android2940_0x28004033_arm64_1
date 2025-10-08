package ke2;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.requestsong.FinderLiveRequestedSongPlayListTabView;
import java.util.List;

/* loaded from: classes9.dex */
public final class l0 extends androidx.viewpager.widget.a {

    /* renamed from: d, reason: collision with root package name */
    public final Context f288883d;

    /* renamed from: e, reason: collision with root package name */
    public final List f288884e;

    /* renamed from: f, reason: collision with root package name */
    public final SparseArray f288885f;

    public l0(Context context, List tabs) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(tabs, "tabs");
        this.f288883d = context;
        this.f288884e = tabs;
        this.f288885f = new SparseArray();
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup container, int i16, Object any) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(any, "any");
        container.removeView((View) any);
        this.f288885f.remove(i16);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f288884e.size();
    }

    @Override // androidx.viewpager.widget.a
    public CharSequence getPageTitle(int i16) {
        Context context = this.f288883d;
        if (i16 == 0) {
            String string = context.getString(R.string.f47705mo3);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        if (i16 == 1) {
            String string2 = context.getString(R.string.f47703mo1);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            return string2;
        }
        if (i16 != 2) {
            return "";
        }
        String string3 = context.getString(R.string.mnn);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        return string3;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup container, int i16) {
        kotlin.jvm.internal.o.g(container, "container");
        Context context = container.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FinderLiveRequestedSongPlayListTabView finderLiveRequestedSongPlayListTabView = new FinderLiveRequestedSongPlayListTabView(context, null, 0, 6, null);
        container.addView(finderLiveRequestedSongPlayListTabView);
        this.f288885f.put(i16, finderLiveRequestedSongPlayListTabView);
        return finderLiveRequestedSongPlayListTabView;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object any) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(any, "any");
        return kotlin.jvm.internal.o.b(view, any);
    }
}
