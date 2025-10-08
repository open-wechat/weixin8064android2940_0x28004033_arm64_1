package com.tencent.mm.plugin.finder.search;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import wq4.wl2;

/* loaded from: classes2.dex */
public final class b extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final int f118189d;

    /* renamed from: e */
    public boolean f118190e;

    /* renamed from: f */
    public int f118191f;

    /* renamed from: g */
    public final /* synthetic */ FinderContactSearchIncludeFollowUI f118192g;

    public b(FinderContactSearchIncludeFollowUI finderContactSearchIncludeFollowUI, int i16, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 1) != 0 ? 3 : i16;
        this.f118192g = finderContactSearchIncludeFollowUI;
        this.f118189d = i16;
    }

    public static void v(b bVar, androidx.recyclerview.widget.h3 h3Var, int i16, boolean z16, int i17, Object obj) {
        wl2 wl2Var;
        String username;
        bVar.getClass();
        boolean z17 = h3Var instanceof c;
        FinderContactSearchIncludeFollowUI finderContactSearchIncludeFollowUI = bVar.f118192g;
        if (z17) {
            if (bVar.getItemViewType(i16) == 1) {
                ((c) h3Var).f118202d.setText(finderContactSearchIncludeFollowUI.getString(R.string.dw3));
                return;
            } else {
                ((c) h3Var).f118202d.setText(finderContactSearchIncludeFollowUI.getString(R.string.dw7));
                return;
            }
        }
        if (bVar.f118189d == 3 && bVar.f118190e && bVar.f118191f != finderContactSearchIncludeFollowUI.f118059m.size()) {
            int i18 = bVar.f118191f + 1;
            ArrayList arrayList = finderContactSearchIncludeFollowUI.f118059m;
            wl2Var = i16 < i18 ? (wl2) arrayList.get(i16 - 1) : (wl2) arrayList.get(i16 - 2);
        } else {
            wl2Var = (wl2) finderContactSearchIncludeFollowUI.f118059m.get(i16);
        }
        kotlin.jvm.internal.o.d(wl2Var);
        FinderContact finderContact = (FinderContact) wl2Var.getCustom(0);
        if (finderContact == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        finderContactSearchIncludeFollowUI.getClass();
        HashMap map = finderContactSearchIncludeFollowUI.f118069w;
        if (!map.containsKey(username)) {
            e0 e0Var = new e0();
            e0Var.f118228b = username;
            e0Var.f118227a = i16;
            e0Var.f118229c = 1;
            e0Var.f118230d = System.currentTimeMillis();
            map.put(username, e0Var);
            if (map.size() % 30 == 0) {
                finderContactSearchIncludeFollowUI.P6(false);
            }
        }
        kotlin.jvm.internal.o.e(h3Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.search.FinderMixSearchContactItemHolder");
        u2 u2Var = (u2) h3Var;
        a aVar = new a(finderContactSearchIncludeFollowUI, i16);
        boolean z18 = i16 != 0;
        int i19 = u2.B;
        u2Var.j(wl2Var, aVar, null, z18);
        View viewFindViewById = h3Var.itemView.findViewById(R.id.gbd);
        if (viewFindViewById != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI$ContactSearchProfileAdapter", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI$ContactSearchProfileAdapter", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById2 = h3Var.itemView.findViewById(R.id.gak);
        if (viewFindViewById2 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI$ContactSearchProfileAdapter", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI$ContactSearchProfileAdapter", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderContact finderContact2 = (FinderContact) wl2Var.getCustom(0);
        if (((finderContact2 != null ? finderContact2.getOne_time_flag() : 0) & 4) > 0) {
            View viewFindViewById3 = h3Var.itemView.findViewById(R.id.eom);
            if (viewFindViewById3 == null) {
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI$ContactSearchProfileAdapter", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI$ContactSearchProfileAdapter", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewFindViewById4 = h3Var.itemView.findViewById(R.id.eom);
        if (viewFindViewById4 == null) {
            return;
        }
        ArrayList arrayList5 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(viewFindViewById4, arrayList5.toArray(), "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI$ContactSearchProfileAdapter", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI$ContactSearchProfileAdapter", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        int i16 = this.f118189d;
        FinderContactSearchIncludeFollowUI finderContactSearchIncludeFollowUI = this.f118192g;
        if (i16 == 3 && finderContactSearchIncludeFollowUI.f118059m.size() != 0) {
            this.f118191f = 0;
            this.f118190e = false;
            Iterator it = finderContactSearchIncludeFollowUI.f118059m.iterator();
            while (it.hasNext()) {
                wl2 wl2Var = (wl2) it.next();
                int i17 = FinderContactSearchIncludeFollowUI.F;
                StringBuilder sb6 = new StringBuilder("getItemCount isFollow:");
                FinderContact finderContact = (FinderContact) wl2Var.getCustom(0);
                sb6.append(finderContact != null ? finderContact.getUsername() : null);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderContactSearchIncludeFollowUI", sb6.toString(), null);
                b32.g gVar = b32.h.f11556a;
                FinderContact finderContact2 = (FinderContact) wl2Var.getCustom(0);
                if (!b32.g.h(gVar, finderContact2 != null ? finderContact2.getUsername() : null, null, false, false, 14, null)) {
                    break;
                }
                this.f118190e = true;
                this.f118191f++;
            }
            if (this.f118190e) {
                return this.f118191f == finderContactSearchIncludeFollowUI.f118059m.size() ? finderContactSearchIncludeFollowUI.f118059m.size() : finderContactSearchIncludeFollowUI.f118059m.size() + 2;
            }
        }
        return finderContactSearchIncludeFollowUI.f118059m.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (this.f118189d != 3 || !this.f118190e || this.f118191f == this.f118192g.f118059m.size()) {
            return 3;
        }
        if (i16 == 0) {
            return 1;
        }
        return i16 == this.f118191f + 1 ? 2 : 3;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16, List payloads) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        v(this, holder, i16, false, 4, null);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        FinderContactSearchIncludeFollowUI finderContactSearchIncludeFollowUI = this.f118192g;
        if (i16 == 3) {
            AppCompatActivity context = finderContactSearchIncludeFollowUI.getContext();
            kotlin.jvm.internal.o.d(context);
            View viewInflate = context.getLayoutInflater().inflate(R.layout.av9, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new u2(viewInflate, false, false, true, 6, null);
        }
        AppCompatActivity context2 = finderContactSearchIncludeFollowUI.getContext();
        kotlin.jvm.internal.o.d(context2);
        View viewInflate2 = context2.getLayoutInflater().inflate(R.layout.b5j, parent, false);
        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
        return new c(finderContactSearchIncludeFollowUI, viewInflate2);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        v(this, holder, i16, false, 4, null);
    }
}
