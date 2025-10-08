package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.al2;
import wq4.u06;

/* loaded from: classes2.dex */
public final class gu implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ tu f97905d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f97906e;

    /* renamed from: f */
    public final /* synthetic */ int f97907f;

    public gu(tu tuVar, c75.s0 s0Var, int i16) {
        this.f97905d = tuVar;
        this.f97906e = s0Var;
        this.f97907f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderStreamCardAlbumConvert$onCreateViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        tu tuVar = this.f97905d;
        if (tuVar.f98941n) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderStreamCardAlbumConvert", "isRefreshing", null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderStreamCardAlbumConvert$onCreateViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        tuVar.f98941n = true;
        c75.s0 s0Var = this.f97906e;
        com.tencent.mm.plugin.finder.feed.kr krVar = (com.tencent.mm.plugin.finder.feed.kr) s0Var.f20435i;
        long jCurrentTimeMillis = System.currentTimeMillis() - tuVar.f98950w.f99036c;
        int iIndexOf = tuVar.f98935e.C.getDataListJustForAdapter().indexOf(krVar);
        fk2.l4 l4Var = fk2.l4.f230460a;
        String string = krVar.f101352d.getString(1);
        String str = string == null ? "" : string;
        al2 al2Var = tuVar.f98938h;
        if (al2Var == null) {
            kotlin.jvm.internal.o.o("contextObj");
            throw null;
        }
        l4Var.a(str, krVar, iIndexOf, jCurrentTimeMillis, al2Var);
        String string2 = krVar.f101352d.getString(1);
        String str2 = string2 != null ? string2 : "";
        long j16 = krVar.f101352d.getLong(14);
        al2 al2Var2 = tuVar.f98938h;
        if (al2Var2 == null) {
            kotlin.jvm.internal.o.o("contextObj");
            throw null;
        }
        l4Var.b(str2, j16, 3, 0L, al2Var2, iIndexOf);
        View viewFindViewById = view.findViewById(R.id.lr0);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderStreamCardAlbumConvert$onCreateViewHolder$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/convert/FinderStreamCardAlbumConvert$onCreateViewHolder$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = view.findViewById(R.id.lr3);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderStreamCardAlbumConvert$onCreateViewHolder$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/convert/FinderStreamCardAlbumConvert$onCreateViewHolder$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        u06 u06VarQ = tuVar.q(krVar);
        List listC = ph5.b0.c(u06VarQ);
        al2 al2Var3 = tuVar.f98938h;
        if (al2Var3 == null) {
            kotlin.jvm.internal.o.o("contextObj");
            throw null;
        }
        g32.o2 o2Var = new g32.o2(listC, al2Var3);
        o2Var.f66560i = true;
        o2Var.j();
        tuVar.p(true, krVar, u06VarQ, new fu(view, tuVar, s0Var, this.f97907f));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderStreamCardAlbumConvert$onCreateViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
