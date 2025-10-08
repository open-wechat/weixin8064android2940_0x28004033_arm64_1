package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class db implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ gj4.j f175939d;

    public db(gj4.j jVar) {
        this.f175939d = jVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        ArrayList<ab> arrayList;
        cb cbVar = ib.f176127e;
        kotlin.jvm.internal.o.d(cbVar);
        boolean z16 = cbVar.f176535a;
        gj4.j jVar = this.f175939d;
        if (z16) {
            cb cbVar2 = ib.f176127e;
            kotlin.jvm.internal.o.d(cbVar2);
            if (cbVar2.a()) {
                g4Var.h(2147483646, jVar.f247396a.getString(R.string.hr_), R.raw.icons_filled_share, jVar.f247396a.getResources().getColor(R.color.m));
            }
        }
        cb cbVar3 = ib.f176128f;
        kotlin.jvm.internal.o.d(cbVar3);
        if (cbVar3.f176535a) {
            cb cbVar4 = ib.f176128f;
            kotlin.jvm.internal.o.d(cbVar4);
            if (cbVar4.a()) {
                g4Var.h(2147483645, jVar.f247396a.getString(R.string.hra), R.raw.bottomsheet_icon_moment, 0);
            }
        }
        bb bbVar = ib.f176129g;
        if (bbVar == null || (arrayList = bbVar.f175899c) == null) {
            return;
        }
        for (ab abVar : arrayList) {
            g4Var.n(abVar.f175875b, abVar.f175874a, new BitmapDrawable(jVar.f247396a.getResources(), abVar.f175877d), 0);
        }
    }
}
