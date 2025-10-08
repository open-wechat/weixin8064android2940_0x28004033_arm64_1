package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.pk.factory.FinderLiveAnchorPkConvertFactory;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import wq4.th1;

/* loaded from: classes3.dex */
public final class mn implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final tb2.e f112513d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewGroup f112514e;

    /* renamed from: f, reason: collision with root package name */
    public final RecyclerView f112515f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f112516g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f112517h;

    /* renamed from: i, reason: collision with root package name */
    public final ViewGroup f112518i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f112519m;

    /* renamed from: n, reason: collision with root package name */
    public final WeImageView f112520n;

    /* renamed from: o, reason: collision with root package name */
    public final View f112521o;

    /* renamed from: p, reason: collision with root package name */
    public String f112522p;

    /* renamed from: q, reason: collision with root package name */
    public byte[] f112523q;

    /* renamed from: r, reason: collision with root package name */
    public final HashSet f112524r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f112525s;

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.view.a2 f112526t;

    public mn(tb2.e liveData, ViewGroup root) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(root, "root");
        this.f112513d = liveData;
        this.f112514e = root;
        RecyclerView recyclerView = (RecyclerView) root.findViewById(R.id.eka);
        this.f112515f = recyclerView;
        this.f112516g = (TextView) root.findViewById(R.id.fan);
        ArrayList arrayList = new ArrayList();
        this.f112517h = arrayList;
        ViewGroup viewGroup = (ViewGroup) root.findViewById(R.id.lng);
        this.f112518i = viewGroup;
        this.f112519m = (TextView) root.findViewById(R.id.lnh);
        this.f112520n = (WeImageView) root.findViewById(R.id.lnf);
        this.f112521o = root.findViewById(R.id.jjf);
        this.f112524r = new HashSet();
        this.f112525s = new ArrayList();
        recyclerView.setLayoutManager(new FinderLiveMicRecommAnchorsCardPanelWidget$1(root.getContext()));
        recyclerView.setAdapter(new hn(new FinderLiveAnchorPkConvertFactory(liveData, new in(this)), arrayList));
        recyclerView.O(new jn(this));
        viewGroup.setOnClickListener(this);
    }

    public final void a() throws Resources.NotFoundException {
        ArrayList arrayListB = b();
        int size = arrayListB.size();
        ArrayList arrayList = this.f112517h;
        if (arrayList.size() <= 3) {
            c(arrayListB);
        } else {
            d(arrayListB);
        }
        ViewGroup viewGroup = this.f112518i;
        if (size <= 3) {
            viewGroup.setVisibility(8);
            View view = this.f112521o;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveMicRecommAnchorsCardPanelWidget", "checkPanelShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveMicRecommAnchorsCardPanelWidget", "checkPanelShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            viewGroup.setVisibility(0);
            View view2 = this.f112521o;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveMicRecommAnchorsCardPanelWidget", "checkPanelShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveMicRecommAnchorsCardPanelWidget", "checkPanelShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ViewGroup viewGroup2 = this.f112514e;
        this.f112516g.setText(viewGroup2.getContext().getResources().getString(R.string.dvp, Integer.valueOf(size)));
        if (arrayList.size() > 0) {
            viewGroup2.setVisibility(0);
        } else {
            viewGroup2.setVisibility(8);
        }
    }

    public final ArrayList b() {
        Object next;
        Object next2;
        Object next3;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(this.f112525s);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next4 = it.next();
            th1 th1Var = (th1) next4;
            List list = ((zd2.d4) this.f112513d.a(zd2.d4.class)).f443706s;
            kotlin.jvm.internal.o.f(list, "<get-anchorPkMicUserList>(...)");
            synchronized (list) {
                Iterator it5 = list.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Object next5 = it5.next();
                    String str = ((xd2.p) next5).f422721c;
                    FinderContact finderContact = (FinderContact) th1Var.getCustom(0);
                    if (kotlin.jvm.internal.o.b(str, finderContact != null ? finderContact.getUsername() : null)) {
                        obj = next5;
                        break;
                    }
                }
            }
            if (obj == null) {
                arrayList3.add(next4);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            th1 th1Var2 = (th1) obj2;
            List list2 = ((zd2.d4) this.f112513d.a(zd2.d4.class)).f443708t;
            kotlin.jvm.internal.o.f(list2, "<get-anchorPkMicUserTempList>(...)");
            synchronized (list2) {
                Iterator it6 = list2.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it6.next();
                    String str2 = ((xd2.p) next3).f422721c;
                    FinderContact finderContact2 = (FinderContact) th1Var2.getCustom(0);
                    if (kotlin.jvm.internal.o.b(str2, finderContact2 != null ? finderContact2.getUsername() : null)) {
                        break;
                    }
                }
            }
            if (next3 == null) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : arrayList4) {
            th1 th1Var3 = (th1) obj3;
            List list3 = ((zd2.d4) this.f112513d.a(zd2.d4.class)).f443698o;
            kotlin.jvm.internal.o.f(list3, "<get-linkMicUserList>(...)");
            synchronized (list3) {
                Iterator it7 = list3.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it7.next();
                    String str3 = ((xd2.p) next2).f422721c;
                    FinderContact finderContact3 = (FinderContact) th1Var3.getCustom(0);
                    if (kotlin.jvm.internal.o.b(str3, finderContact3 != null ? finderContact3.getUsername() : null)) {
                        break;
                    }
                }
            }
            if (next2 == null) {
                arrayList5.add(obj3);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj4 : arrayList5) {
            th1 th1Var4 = (th1) obj4;
            List list4 = ((zd2.d4) this.f112513d.a(zd2.d4.class)).f443699p;
            kotlin.jvm.internal.o.f(list4, "<get-recomApplylinkMicUserList>(...)");
            synchronized (list4) {
                Iterator it8 = list4.iterator();
                while (true) {
                    if (!it8.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it8.next();
                    String str4 = ((xd2.p) next).f422721c;
                    FinderContact finderContact4 = (FinderContact) th1Var4.getCustom(0);
                    if (kotlin.jvm.internal.o.b(str4, finderContact4 != null ? finderContact4.getUsername() : null)) {
                        break;
                    }
                }
            }
            if (!(((xd2.p) next) != null ? r10.l() : false)) {
                arrayList6.add(obj4);
            }
        }
        arrayList.addAll(arrayList6);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.List] */
    public final void c(ArrayList arrayList) {
        ArrayList arrayList2;
        this.f112517h.clear();
        synchronized (arrayList) {
            arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(new ga2.e((th1) it.next()));
            }
        }
        int size = arrayList2.size();
        ArrayList arrayListSubList = arrayList2;
        if (size > 3) {
            arrayListSubList = arrayList2.subList(0, 3);
        }
        kotlin.jvm.internal.o.d(arrayListSubList);
        this.f112517h.addAll(arrayListSubList);
        androidx.recyclerview.widget.c2 adapter = this.f112515f.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        this.f112519m.setText(this.f112514e.getContext().getResources().getString(R.string.dvq));
        this.f112520n.setRotation(90.0f);
    }

    public final void d(ArrayList arrayList) {
        ArrayList arrayList2;
        this.f112517h.clear();
        synchronized (arrayList) {
            arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(new ga2.e((th1) it.next()));
            }
        }
        this.f112517h.addAll(arrayList2);
        androidx.recyclerview.widget.c2 adapter = this.f112515f.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        this.f112519m.setText(this.f112514e.getContext().getResources().getString(R.string.duz));
        this.f112520n.setRotation(-90.0f);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveMicRecommAnchorsCardPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.lng) {
            ArrayList arrayListB = b();
            if (this.f112517h.size() > 3) {
                c(arrayListB);
            } else {
                d(arrayListB);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveMicRecommAnchorsCardPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
