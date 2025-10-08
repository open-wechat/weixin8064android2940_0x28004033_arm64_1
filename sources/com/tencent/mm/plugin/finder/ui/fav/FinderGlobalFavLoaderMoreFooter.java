package com.tencent.mm.plugin.finder.ui.fav;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import sf2.j5;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\u0004\b\u001c\u0010\u001dB%\b\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001e\u001a\u00020\f\u00a2\u0006\u0004\b\u001c\u0010\u001fR*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u00038\u0006\u00a2\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006 "}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavLoaderMoreFooter;", "Landroid/widget/RelativeLayout;", "Li75/c;", "", "Lsf2/j5;", "e", "Ljava/util/List;", "getDataList", "()Ljava/util/List;", "setDataList", "(Ljava/util/List;)V", "dataList", "", "f", "getAvailiableList", "availiableList", "Landroid/view/View;", "getView", "()Landroid/view/View;", "view", "Lm75/c;", "getSpinnerStyle", "()Lm75/c;", "spinnerStyle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class FinderGlobalFavLoaderMoreFooter extends RelativeLayout implements i75.c {

    /* renamed from: d, reason: collision with root package name */
    public boolean f121459d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public List dataList;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final List availiableList;

    public FinderGlobalFavLoaderMoreFooter(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // i75.c
    public boolean a(boolean z16) {
        if (this.f121459d == z16) {
            return true;
        }
        this.f121459d = z16;
        View viewFindViewById = findViewById(R.id.ilg);
        View viewFindViewById2 = findViewById(R.id.ilh);
        int size = 0;
        if (!z16) {
            if (viewFindViewById2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavLoaderMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavLoaderMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById == null) {
                return true;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavLoaderMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavLoaderMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return true;
        }
        if (viewFindViewById2 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavLoaderMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavLoaderMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (x8.L0(this.dataList)) {
            if (viewFindViewById == null) {
                return true;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavLoaderMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavLoaderMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return true;
        }
        if (viewFindViewById != null) {
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById, arrayList5.toArray(), "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavLoaderMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavLoaderMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        List list = this.dataList;
        if (list != null) {
            ArrayList arrayList6 = new ArrayList();
            for (Object obj : list) {
                if (this.availiableList.contains(Integer.valueOf(((j5) obj).h()))) {
                    arrayList6.add(obj);
                }
            }
            size = arrayList6.size();
        }
        TextView textView = viewFindViewById != null ? (TextView) viewFindViewById.findViewById(R.id.bdz) : null;
        if (textView == null) {
            return true;
        }
        textView.setText(j(size));
        return true;
    }

    @Override // k75.e
    public void b(i75.f refreshLayout, m75.b oldState, m75.b newState) {
        View viewFindViewById;
        kotlin.jvm.internal.o.g(refreshLayout, "refreshLayout");
        kotlin.jvm.internal.o.g(oldState, "oldState");
        kotlin.jvm.internal.o.g(newState, "newState");
        if (this.f121459d) {
            return;
        }
        if ((newState == m75.b.f303036o || newState == m75.b.f303035n) && (viewFindViewById = findViewById(R.id.ilh)) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavLoaderMoreFooter", "onStateChanged", "(Lcom/tencent/mm/view/refreshLayout/interfaces/IRefreshLayout;Lcom/tencent/mm/view/refreshLayout/status/RefreshState;Lcom/tencent/mm/view/refreshLayout/status/RefreshState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavLoaderMoreFooter", "onStateChanged", "(Lcom/tencent/mm/view/refreshLayout/interfaces/IRefreshLayout;Lcom/tencent/mm/view/refreshLayout/status/RefreshState;Lcom/tencent/mm/view/refreshLayout/status/RefreshState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // i75.g
    public void c(float f16, int i16, int i17) {
    }

    @Override // i75.g
    public void e(i75.f refreshLayout, int i16, int i17) {
        kotlin.jvm.internal.o.g(refreshLayout, "refreshLayout");
    }

    @Override // i75.g
    public void f(i75.f refreshLayout, int i16, int i17) {
        kotlin.jvm.internal.o.g(refreshLayout, "refreshLayout");
    }

    @Override // i75.g
    public void g(i75.e kernel, int i16, int i17) {
        kotlin.jvm.internal.o.g(kernel, "kernel");
    }

    public final List<Integer> getAvailiableList() {
        return this.availiableList;
    }

    public final List<j5> getDataList() {
        return this.dataList;
    }

    @Override // i75.g
    public m75.c getSpinnerStyle() {
        return m75.c.f303054b;
    }

    @Override // i75.g
    public View getView() {
        return this;
    }

    @Override // i75.g
    public int h(i75.f refreshLayout, boolean z16) {
        kotlin.jvm.internal.o.g(refreshLayout, "refreshLayout");
        return 0;
    }

    @Override // i75.g
    public void i(boolean z16, float f16, int i16, int i17, int i18) {
    }

    public String j(int i16) throws Resources.NotFoundException {
        String string = getContext().getResources().getString(R.string.d0f, Integer.valueOf(i16));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public final void k() {
        int size;
        View viewFindViewById = findViewById(R.id.ilg);
        List list = this.dataList;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (this.availiableList.contains(Integer.valueOf(((j5) obj).h()))) {
                    arrayList.add(obj);
                }
            }
            size = arrayList.size();
        } else {
            size = 0;
        }
        TextView textView = viewFindViewById != null ? (TextView) viewFindViewById.findViewById(R.id.bdz) : null;
        if (textView == null) {
            return;
        }
        textView.setText(j(size));
    }

    public final void setDataList(List<? extends j5> list) {
        this.dataList = list;
    }

    public FinderGlobalFavLoaderMoreFooter(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.availiableList = ph5.c0.i(3002, 4, 9, 3001, 2, -3, -5, -7, 10002);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, yc0.a.f433693c);
        kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            View.inflate(getContext(), resourceId, this);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
