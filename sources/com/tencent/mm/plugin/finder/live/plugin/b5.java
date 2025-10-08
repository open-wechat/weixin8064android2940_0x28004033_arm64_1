package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b5 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ d5 f106051d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f106052e;

    /* renamed from: f */
    public final /* synthetic */ ArrayList f106053f;

    public b5(d5 d5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.f106051d = d5Var;
        this.f106052e = arrayList;
        this.f106053f = arrayList2;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        d5 d5Var = this.f106051d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = d5Var.f106336r;
        if (i1Var != null) {
            i1Var.o(null);
        }
        g4Var.clear();
        ArrayList arrayList = this.f106052e;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            ArrayList arrayList2 = this.f106053f;
            if (i16 == 0) {
                Object obj = arrayList2.get(i16);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                ((tw4.h4) g4Var.f(((Number) obj).intValue(), (CharSequence) arrayList.get(i16))).f367660p = d5Var.f3734d.getContext().getString(R.string.e_l);
            } else {
                Object obj2 = arrayList2.get(i16);
                kotlin.jvm.internal.o.f(obj2, "get(...)");
                g4Var.f(((Number) obj2).intValue(), (CharSequence) arrayList.get(i16));
            }
        }
    }
}
