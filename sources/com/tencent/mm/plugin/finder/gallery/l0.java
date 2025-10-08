package com.tencent.mm.plugin.finder.gallery;

import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class l0 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f105555d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderGalleryTabView f105556e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f105557f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f105558g;

    public l0(WxRecyclerAdapter wxRecyclerAdapter, FinderGalleryTabView finderGalleryTabView, ArrayList arrayList, i iVar) {
        this.f105555d = wxRecyclerAdapter;
        this.f105556e = finderGalleryTabView;
        this.f105557f = arrayList;
        this.f105558g = iVar;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) throws Resources.NotFoundException {
        Object obj;
        c2 adapter2;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = i16 - this.f105555d.X();
        FinderGalleryTabView finderGalleryTabView = this.f105556e;
        String str = finderGalleryTabView.f105505d;
        StringBuilder sb6 = new StringBuilder("click item ");
        ArrayList arrayList = this.f105557f;
        if (iX < 0 || iX >= arrayList.size()) {
            obj = "";
        } else {
            obj = arrayList.get(iX);
            kotlin.jvm.internal.o.f(obj, "get(...)");
        }
        sb6.append(obj);
        sb6.append(" pos:");
        sb6.append(iX);
        m2.j(str, sb6.toString(), null);
        j0 j0Var = (j0) holder.f20435i;
        if (j0Var != null) {
            i0 i0Var = j0Var.f105552d;
            int i17 = i0Var.f105549a;
            StringBuilder sb7 = new StringBuilder("select item hash:");
            sb7.append(j0Var.hashCode());
            sb7.append(", title:");
            String str2 = i0Var.f105550b;
            sb7.append(str2);
            sb7.append(", selected:");
            sb7.append(j0Var.f105553e);
            String string = sb7.toString();
            String str3 = finderGalleryTabView.f105505d;
            m2.j(str3, string, null);
            Iterator it = arrayList.iterator();
            while (true) {
                boolean z16 = true;
                if (!it.hasNext()) {
                    break;
                }
                j0 j0Var2 = (j0) it.next();
                if (j0Var2.f105552d.f105549a != i17) {
                    z16 = false;
                }
                j0Var2.f105553e = z16;
            }
            WxRecyclerView recyclerView = finderGalleryTabView.getRecyclerView();
            if (recyclerView != null && (adapter2 = recyclerView.getAdapter()) != null) {
                adapter2.notifyItemRangeChanged(0, adapter2.getItemCount(), 1);
                m2.j(str3, "refresh itemCount:" + adapter2.getItemCount(), null);
            }
            i iVar = this.f105558g;
            iVar.getClass();
            Iterator it5 = iVar.f105542f.iterator();
            int i18 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    i18 = -1;
                    break;
                } else {
                    if (((j0) it5.next()).f105552d.f105549a == i0Var.f105549a) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
            m2.j(iVar.f105540d, "onSelectTab title:" + str2 + ", index:" + i18, null);
            FinderViewPager finderViewPager = iVar.f105543g;
            if (finderViewPager.getCurrentItem() != i18) {
                finderViewPager.setCurrentItem(i18, false);
            }
        }
    }
}
