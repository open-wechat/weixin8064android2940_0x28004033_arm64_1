package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Gallery;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.base.MultiTouchImageView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class y6 extends BaseAdapter {

    /* renamed from: d */
    public final ArrayList f122268d = new ArrayList();

    /* renamed from: e */
    public boolean f122269e;

    /* renamed from: f */
    public final /* synthetic */ FinderImagePreviewUI f122270f;

    public y6(FinderImagePreviewUI finderImagePreviewUI) {
        this.f122270f = finderImagePreviewUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f122268d.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (String) this.f122268d.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        gj0.c cVarA;
        kotlin.jvm.internal.o.g(viewGroup, "viewGroup");
        FinderImagePreviewUI finderImagePreviewUI = this.f122270f;
        if (view == null) {
            view = new MultiTouchImageView(finderImagePreviewUI, 0, 0);
            view.setLayoutParams(new Gallery.LayoutParams(-1, -1));
        }
        boolean z16 = this.f122269e;
        ArrayList arrayList = this.f122268d;
        if (z16) {
            fj0.a aVar = fj0.e.f229622b;
            String str = (String) arrayList.get(i16);
            kotlin.jvm.internal.o.d(str);
            gj0.c cVarH = aVar.h(str);
            cVarH.f247285d = new v6(finderImagePreviewUI);
            ((gj0.b) cVarH).c((ImageView) view);
        } else {
            boolean z17 = finderImagePreviewUI.f120913w;
            d05.u uVar = d05.u.f207372a;
            if (z17) {
                oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) uVar.e(pp2.f5.class).c(oe2.r4.class))).N).getValue());
                String str2 = (String) arrayList.get(i16);
                boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                cVarA = m1Var.a(new oe2.w(str2 != null ? str2 : "", f40.V));
            } else {
                oe2.m1 m1Var2 = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) uVar.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
                String str3 = (String) arrayList.get(i16);
                boolean z19 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                cVarA = m1Var2.a(new oe2.z3(str3 != null ? str3 : "", f40.f119621e));
            }
            if (cVarA instanceof gj0.b) {
                ((gj0.b) cVarA).j((ImageView) view, new x6(finderImagePreviewUI));
            }
        }
        return view;
    }
}
