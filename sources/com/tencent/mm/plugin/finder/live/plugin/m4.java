package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class m4 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ t4 f107397d;

    /* renamed from: e */
    public final /* synthetic */ int f107398e;

    /* renamed from: f */
    public final /* synthetic */ int f107399f;

    /* renamed from: g */
    public final /* synthetic */ int f107400g;

    /* renamed from: h */
    public final /* synthetic */ int f107401h;

    public m4(t4 t4Var, int i16, int i17, int i18, int i19) {
        this.f107397d = t4Var;
        this.f107398e = i16;
        this.f107399f = i17;
        this.f107400g = i18;
        this.f107401h = i19;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        LinkedList linkedList;
        LinkedList linkedList2;
        t4 t4Var = this.f107397d;
        wq4.qe0 qe0Var = ((h62.g) t4Var.P0(h62.g.class)).f259260g;
        boolean z16 = ((qe0Var == null || (linkedList2 = qe0Var.f408220d) == null) ? 0 : linkedList2.size()) > 0;
        ViewGroup viewGroup = t4Var.f3734d;
        if (z16) {
            g4Var.f(this.f107398e, viewGroup.getContext().getResources().getString(R.string.ljx));
        } else {
            g4Var.f(this.f107399f, viewGroup.getContext().getResources().getString(R.string.ljv));
        }
        wq4.qe0 qe0Var2 = ((h62.g) t4Var.P0(h62.g.class)).f259260g;
        if (((qe0Var2 == null || (linkedList = qe0Var2.f408221e) == null) ? 0 : linkedList.size()) > 0) {
            g4Var.f(this.f107400g, viewGroup.getContext().getResources().getString(R.string.ljt));
        } else {
            g4Var.f(this.f107401h, viewGroup.getContext().getResources().getString(R.string.ljs));
        }
    }
}
