package com.tencent.mm.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import tw4.e4;
import tw4.f4;

/* loaded from: classes10.dex */
public class MMLoadMoreListView extends ListView {

    /* renamed from: d, reason: collision with root package name */
    public View f185895d;

    /* renamed from: e, reason: collision with root package name */
    public f4 f185896e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f185897f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f185898g;

    public MMLoadMoreListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185895d = null;
        this.f185896e = null;
        this.f185897f = false;
        d();
    }

    public void b() {
        if (this.f185895d != null) {
            this.f185898g.setVisibility(8);
            View view = this.f185895d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/ui/base/MMLoadMoreListView", "dismissFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/ui/base/MMLoadMoreListView", "dismissFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void c() {
        if (this.f185895d.getParent() == null) {
            if (this.f185895d == null) {
                f();
            }
            try {
                removeFooterView(this.f185895d);
                addFooterView(this.f185895d);
            } catch (Exception unused) {
            }
        }
        this.f185898g.setVisibility(0);
        View view = this.f185895d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/ui/base/MMLoadMoreListView", "displayFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/ui/base/MMLoadMoreListView", "displayFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void d() {
        if (this.f185895d == null) {
            f();
            addFooterView(this.f185895d);
            View view = this.f185895d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/ui/base/MMLoadMoreListView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/ui/base/MMLoadMoreListView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void f() {
        View viewInflate = View.inflate(getContext(), R.layout.byg, null);
        this.f185895d = viewInflate;
        this.f185898g = (TextView) viewInflate.findViewById(R.id.gc7);
        View view = this.f185895d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/ui/base/MMLoadMoreListView", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/ui/base/MMLoadMoreListView", "initFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void g() {
        setOnScrollListener(new e4(this));
    }

    public boolean getScroll2Top() {
        return getFirstVisiblePosition() == 0 && getChildAt(0) != null && getChildAt(0).getTop() == getPaddingTop();
    }

    public void setFooterTips(String str) {
        this.f185898g.setText(str);
    }

    public void setOnFootrClickListener(View.OnClickListener onClickListener) {
        this.f185898g.setOnClickListener(onClickListener);
    }

    public void setOnLoadMoreListener(f4 f4Var) {
        this.f185896e = f4Var;
    }

    public MMLoadMoreListView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185895d = null;
        this.f185896e = null;
        this.f185897f = false;
        d();
    }
}
