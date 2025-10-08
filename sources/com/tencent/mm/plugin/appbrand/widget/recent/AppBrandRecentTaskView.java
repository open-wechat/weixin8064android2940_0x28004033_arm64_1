package com.tencent.mm.plugin.appbrand.widget.recent;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class AppBrandRecentTaskView extends AppBrandBaseTaskView {

    /* renamed from: o */
    public static final wt0.r f86624o = new wt0.n0();

    /* renamed from: g */
    public final ArrayList f86625g;

    /* renamed from: h */
    public AppBrandRecentTaskRecyclerView f86626h;

    /* renamed from: i */
    public e0 f86627i;

    /* renamed from: m */
    public AppBrandTaskRecyclerView f86628m;

    /* renamed from: n */
    public b0 f86629n;

    public AppBrandRecentTaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f86625g = new ArrayList();
        a();
    }

    public void a() {
        View viewInflate = ad.b(getContext()).inflate(R.layout.dy6, (ViewGroup) null);
        addView(viewInflate, new FrameLayout.LayoutParams(-1, -2));
        this.f86626h = (AppBrandRecentTaskRecyclerView) viewInflate.findViewById(R.id.sd7);
        this.f86628m = (AppBrandTaskRecyclerView) viewInflate.findViewById(R.id.sd6);
        this.f86626h.setLayoutManager(new z(this, getContext(), 3, 1, false));
        e0 e0Var = new e0(this);
        this.f86627i = e0Var;
        this.f86626h.setAdapter(e0Var);
        this.f86626h.f1(getContext(), is4.a.B(getContext()));
        this.f86626h.setLineGap(is4.a.f(getContext(), R.dimen.cn));
        this.f86629n = new b0(this);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.wxapp_recent_use_new, 0) == 5) {
            this.f86626h.setVisibility(8);
            this.f86628m.setVisibility(0);
            this.f86628m.setLayoutManager(new a0(this, getContext(), 4, 1, false));
            this.f86628m.setAdapter(this.f86629n);
            this.f86628m.f1(getContext(), is4.a.B(getContext()));
            this.f86628m.setLineGap(is4.a.f(getContext(), R.dimen.dv));
        }
    }

    public int getCount() {
        return this.f86625g.size();
    }

    public void setData(List<w0> list) {
        ArrayList arrayList = this.f86625g;
        arrayList.clear();
        if (list == null || list.isEmpty()) {
            setVisibility(8);
        } else {
            arrayList.addAll(list);
            setVisibility(0);
        }
        this.f86627i.notifyDataSetChanged();
        this.f86629n.notifyDataSetChanged();
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(list != null ? list.size() : 0);
        m2.j("MicroMsg.AppBrandTask.AppBrandRecentTaskView", "setData size:%d", objArr);
    }

    public AppBrandRecentTaskView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f86625g = new ArrayList();
        a();
    }
}
