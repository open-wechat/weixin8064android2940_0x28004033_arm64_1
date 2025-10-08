package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.pk.factory.FinderLiveAnchorPkConvertFactory;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class cn implements View.OnClickListener {

    /* renamed from: d */
    public final tb2.e f111453d;

    /* renamed from: e */
    public final ViewGroup f111454e;

    /* renamed from: f */
    public final RecyclerView f111455f;

    /* renamed from: g */
    public final TextView f111456g;

    /* renamed from: h */
    public final ArrayList f111457h;

    /* renamed from: i */
    public final ArrayList f111458i;

    /* renamed from: m */
    public final ViewGroup f111459m;

    /* renamed from: n */
    public final TextView f111460n;

    /* renamed from: o */
    public final WeImageView f111461o;

    /* renamed from: p */
    public final View f111462p;

    /* renamed from: q */
    public com.tencent.mm.plugin.finder.live.view.a2 f111463q;

    public cn(tb2.e liveData, ViewGroup root) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(root, "root");
        this.f111453d = liveData;
        this.f111454e = root;
        RecyclerView recyclerView = (RecyclerView) root.findViewById(R.id.ekb);
        this.f111455f = recyclerView;
        this.f111456g = (TextView) root.findViewById(R.id.fao);
        ArrayList arrayList = new ArrayList();
        this.f111457h = arrayList;
        this.f111458i = new ArrayList();
        ViewGroup viewGroup = (ViewGroup) root.findViewById(R.id.lzu);
        this.f111459m = viewGroup;
        this.f111460n = (TextView) root.findViewById(R.id.lzv);
        this.f111461o = (WeImageView) root.findViewById(R.id.by);
        this.f111462p = root.findViewById(R.id.jjg);
        recyclerView.setLayoutManager(new FinderLiveMicAcceptAnchorsCardPanelWidget$1(root.getContext()));
        recyclerView.setAdapter(new an(new FinderLiveAnchorPkConvertFactory(liveData, new bn(this)), arrayList));
        viewGroup.setOnClickListener(this);
    }

    public final void a() throws Resources.NotFoundException {
        ArrayList arrayList;
        List list;
        ArrayList<xd2.p> arrayList2;
        this.f111458i.clear();
        tb2.e eVar = this.f111453d;
        if (eVar == null || (list = ((zd2.d4) eVar.a(zd2.d4.class)).f443698o) == null) {
            arrayList = null;
        } else {
            synchronized (list) {
                arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (((xd2.p) obj).f422726h) {
                        arrayList2.add(obj);
                    }
                }
            }
            synchronized (arrayList2) {
                arrayList = new ArrayList(ph5.d0.q(arrayList2, 10));
                for (xd2.p pVar : arrayList2) {
                    kotlin.jvm.internal.o.d(pVar);
                    arrayList.add(new ga2.d(pVar));
                }
            }
        }
        ArrayList arrayList3 = arrayList instanceof ArrayList ? arrayList : null;
        if (arrayList3 != null) {
            this.f111458i.addAll(arrayList3);
        }
        int size = this.f111458i.size();
        this.f111456g.setText(this.f111454e.getContext().getResources().getString(R.string.dvr, Integer.valueOf(size)));
        if (size <= 3) {
            this.f111459m.setVisibility(8);
            View view = this.f111462p;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveMicAcceptAnchorsCardPanelWidget", "checkPanelShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveMicAcceptAnchorsCardPanelWidget", "checkPanelShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            this.f111459m.setVisibility(0);
            View view2 = this.f111462p;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveMicAcceptAnchorsCardPanelWidget", "checkPanelShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveMicAcceptAnchorsCardPanelWidget", "checkPanelShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.f111457h.size() <= 3) {
            b();
        } else {
            c();
        }
        if (this.f111457h.size() > 0) {
            this.f111454e.setVisibility(0);
        } else {
            this.f111454e.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    public final void b() throws Resources.NotFoundException {
        ArrayList arrayList = this.f111457h;
        arrayList.clear();
        ArrayList arrayList2 = this.f111458i;
        int size = arrayList2.size();
        ArrayList arrayListSubList = arrayList2;
        if (size > 3) {
            arrayListSubList = arrayList2.subList(0, 3);
        }
        kotlin.jvm.internal.o.d(arrayListSubList);
        arrayList.addAll(arrayListSubList);
        androidx.recyclerview.widget.c2 adapter = this.f111455f.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        this.f111460n.setText(this.f111454e.getContext().getResources().getString(R.string.dvs));
        this.f111461o.setRotation(90.0f);
    }

    public final void c() throws Resources.NotFoundException {
        ArrayList arrayList = this.f111457h;
        arrayList.clear();
        arrayList.addAll(this.f111458i);
        androidx.recyclerview.widget.c2 adapter = this.f111455f.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        this.f111460n.setText(this.f111454e.getContext().getResources().getString(R.string.dv0));
        this.f111461o.setRotation(-90.0f);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveMicAcceptAnchorsCardPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.lzu) {
            if (this.f111457h.size() > 3) {
                b();
            } else {
                c();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveMicAcceptAnchorsCardPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
