package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes9.dex */
public final class p0 extends c75.r {

    /* renamed from: e */
    public final Context f114930e;

    /* renamed from: f */
    public final o0 f114931f;

    public p0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f114930e = context;
        this.f114931f = new o0(this);
    }

    @Override // c75.r
    public int e() {
        return R.layout.dvp;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        ug2.k item = (ug2.k) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        boolean z17 = true;
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = true;
        }
        ArrayList arrayList = item.f372858d;
        boolean zIsEmpty = arrayList.isEmpty();
        int i18 = 8;
        Context context = this.f114930e;
        if (zIsEmpty) {
            TabLayout tabLayout = (TabLayout) holder.n(R.id.rjk);
            if (tabLayout != null) {
                tabLayout.setVisibility(8);
            }
            TextView textView = (TextView) holder.n(R.id.rjl);
            if (textView != null) {
                textView.setVisibility(0);
                textView.setText(context.getResources().getString(R.string.f6h));
                return;
            }
            return;
        }
        TextView textView2 = (TextView) holder.n(R.id.rjl);
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TabLayout tabLayout2 = (TabLayout) holder.n(R.id.rjk);
        if (tabLayout2 != null) {
            tabLayout2.setVisibility(0);
            tabLayout2.n();
            Iterator it = arrayList.iterator();
            int i19 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i26 = i19 + 1;
                if (i19 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                String title = (String) next;
                n0 n0Var = new n0(this, context, tabLayout2.l(), z17);
                kotlin.jvm.internal.o.g(title, "title");
                TextView textView3 = n0Var.f114900d;
                if (textView3 != null) {
                    textView3.setText(title);
                }
                n0Var.f114899c = i19;
                int size = arrayList.size();
                Context context2 = n0Var.f114897a;
                int iB = is4.a.b(context2, 12);
                int iB2 = is4.a.b(context2, i18);
                int iB3 = is4.a.b(context2, 12);
                int iB4 = is4.a.b(context2, i18);
                int i27 = n0Var.f114899c;
                if (i27 == 0) {
                    iB = is4.a.b(context2, 24);
                } else if (i27 == size - 1) {
                    iB3 = is4.a.b(context2, 24);
                }
                ea.i iVar = n0Var.f114898b;
                ea.k kVar = iVar.f219942h;
                WeakHashMap weakHashMap = g4.o1.f235921a;
                g4.y0.k(kVar, iB, iB2, iB3, iB4);
                tabLayout2.d(iVar, false);
                i19 = i26;
                i18 = 8;
                z17 = true;
            }
            tabLayout2.K.clear();
            tabLayout2.a(this.f114931f);
            ea.i iVarK = tabLayout2.k(0);
            if (iVarK == null || iVarK.a()) {
                return;
            }
            iVarK.b();
        }
    }
}
