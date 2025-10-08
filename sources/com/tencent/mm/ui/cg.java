package com.tencent.mm.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class cg extends BaseAdapter {

    /* renamed from: d */
    public final /* synthetic */ hg f186465d;

    public cg(hg hgVar, xf xfVar) {
        this.f186465d = hgVar;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f186465d.f195715s.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        hg hgVar = this.f186465d;
        eg egVar = (eg) hgVar.f195715s.get(i16);
        Context context = hgVar.f195716t;
        gg ggVar = new gg(context, egVar);
        boolean z16 = i16 == getCount() - 1;
        View viewInflate = hgVar.f195713q.inflate(R.layout.c1i, viewGroup, false);
        ggVar.f195539f = viewInflate;
        ggVar.f195540g = (TextView) viewInflate.findViewById(R.id.obc);
        ggVar.f195541h = (ImageView) ggVar.f195539f.findViewById(R.id.h5n);
        ggVar.f195542i = (TextView) ggVar.f195539f.findViewById(R.id.k_3);
        ggVar.f195543m = (TextView) ggVar.f195539f.findViewById(R.id.osp);
        ggVar.f195544n = ggVar.f195539f.findViewById(R.id.k7m);
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(egVar.f195442b.f195487a);
        fg fgVar = egVar.f195442b;
        if (!zK0) {
            ggVar.f195540g.setText(fgVar.f195487a);
        }
        int i17 = fgVar.f195490d;
        if (i17 > 0) {
            ggVar.f195540g.setTextColor(is4.a.d(com.tencent.mm.sdk.platformtools.a3.f181960a, i17));
        }
        int i18 = fgVar.f195488b;
        if (i18 > 0) {
            ggVar.f195541h.setVisibility(0);
            ggVar.f195541h.setImageResource(i18);
        } else {
            ggVar.f195541h.setVisibility(8);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0("")) {
            ggVar.f195541h.setContentDescription("");
        }
        ggVar.f195543m.setBackgroundResource(com.tencent.mm.ui.tools.tb.a(context));
        if (z16) {
            ggVar.f195539f.setBackgroundResource(R.drawable.b4h);
        } else {
            ggVar.f195539f.setBackgroundResource(R.drawable.b4g);
        }
        ggVar.f195542i.setTextSize(0, is4.a.f(context, R.dimen.ad4));
        if (!com.tencent.mm.plugin.newtips.model.i.l(egVar.f195441a, ggVar)) {
            boolean z17 = egVar.f195441a;
            com.tencent.mm.plugin.newtips.model.q qVar = com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT;
            if (z17) {
                View view2 = ggVar.f195544n;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/PlusSubMenuHelper$MenuItemView", "compatCallBack", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/PlusSubMenuHelper$MenuItemView", "compatCallBack", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                com.tencent.mm.plugin.newtips.model.i.b(ggVar, qVar, true);
            } else {
                ggVar.f195542i.setVisibility(8);
                ggVar.f195543m.setVisibility(8);
                View view3 = ggVar.f195544n;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/ui/PlusSubMenuHelper$MenuItemView", "compatCallBack", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/ui/PlusSubMenuHelper$MenuItemView", "compatCallBack", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                com.tencent.mm.plugin.newtips.model.i.b(ggVar, com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_NEW, false);
                com.tencent.mm.plugin.newtips.model.i.b(ggVar, com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_COUNTER, false);
                com.tencent.mm.plugin.newtips.model.i.b(ggVar, qVar, false);
            }
        }
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().k(ggVar);
        return ggVar.f195539f;
    }
}
