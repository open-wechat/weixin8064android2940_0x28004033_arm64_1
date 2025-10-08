package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.pk.factory.FinderLiveAnchorPkConvertFactory;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import wq4.th1;

/* loaded from: classes3.dex */
public final class gn implements View.OnClickListener, da2.a {

    /* renamed from: d */
    public final tb2.e f111904d;

    /* renamed from: e */
    public final ViewGroup f111905e;

    /* renamed from: f */
    public final com.tencent.mm.plugin.finder.live.plugin.q7 f111906f;

    /* renamed from: g */
    public final RecyclerView f111907g;

    /* renamed from: h */
    public final ArrayList f111908h;

    /* renamed from: i */
    public final View f111909i;

    /* renamed from: m */
    public final View f111910m;

    /* renamed from: n */
    public final oh5.g f111911n;

    /* renamed from: o */
    public final fn f111912o;

    /* renamed from: p */
    public com.tencent.mm.plugin.finder.live.view.a2 f111913p;

    public gn(tb2.e liveData, ViewGroup root, com.tencent.mm.plugin.finder.live.plugin.q7 plugin) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f111904d = liveData;
        this.f111905e = root;
        this.f111906f = plugin;
        RecyclerView recyclerView = (RecyclerView) root.findViewById(R.id.ek_);
        this.f111907g = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f111908h = arrayList;
        TextView textView = (TextView) root.findViewById(R.id.jjb);
        ViewGroup viewGroup = (ViewGroup) root.findViewById(R.id.jjd);
        this.f111909i = root.findViewById(R.id.jj_);
        this.f111910m = root.findViewById(R.id.jir);
        this.f111911n = oh5.h.a(new en(this));
        this.f111912o = new fn(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(root.getContext()));
        recyclerView.setAdapter(new dn(new FinderLiveAnchorPkConvertFactory(liveData, this), arrayList));
        textView.setOnClickListener(this);
        viewGroup.setOnClickListener(this);
    }

    @Override // da2.a
    public void h(int i16, th1 th1Var) {
        List list;
        Object username;
        FinderContact finderContact;
        tb2.e eVar = this.f111904d;
        if (eVar != null && (list = ((zd2.d4) eVar.a(zd2.d4.class)).f443699p) != null) {
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    username = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    String str = ((xd2.p) next).f422721c;
                    if (th1Var != null && (finderContact = (FinderContact) th1Var.getCustom(0)) != null) {
                        username = finderContact.getUsername();
                    }
                    if (kotlin.jvm.internal.o.b(str, username)) {
                        username = next;
                        break;
                    }
                }
            }
            xd2.p pVar = (xd2.p) username;
            if (pVar != null) {
                pVar.f422730l = 6;
            }
        }
        androidx.recyclerview.widget.c2 adapter = this.f111907g.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        com.tencent.mm.plugin.finder.live.view.a2 a2Var = this.f111913p;
        if (a2Var != null) {
            ((com.tencent.mm.plugin.finder.live.plugin.i7) a2Var).d(th1Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j() {
        /*
            Method dump skipped, instructions count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.gn.j():void");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveMicCardPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        qa2.s sVar = qa2.s.f334078a;
        if (numValueOf != null && numValueOf.intValue() == R.id.jjb) {
            qa2.s.b(sVar, yc2.m2.C, null, null, 0, 0, 30, null);
            com.tencent.mm.plugin.finder.live.view.a2 a2Var = this.f111913p;
            if (a2Var != null) {
                ((com.tencent.mm.plugin.finder.live.plugin.i7) a2Var).a();
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.jjd) {
            sVar.a(yc2.h1.f433923f);
            com.tencent.mm.plugin.finder.live.plugin.q7 q7Var = this.f111906f;
            q7Var.f3734d.setBackground(null);
            q7Var.D1();
            ((ba2.v) ((oh5.n) this.f111911n).getValue()).G(((zd2.p2) this.f111904d.a(zd2.p2.class)).f443986p, true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveMicCardPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
