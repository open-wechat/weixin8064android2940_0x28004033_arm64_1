package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.dr0;
import wq4.ks;

/* loaded from: classes12.dex */
public final class y0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a1 f147023a;

    public y0(a1 a1Var) {
        this.f147023a = a1Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        EditorAudioView.a aVar;
        c2 adapter;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        a1 a1Var = this.f147023a;
        LinearLayout linearLayout = a1Var.f146908t;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            ArrayList arrayList = a1Var.I;
            LinkedList<ks> items = ((dr0) fVar.f66523d).f397523d;
            kotlin.jvm.internal.o.f(items, "items");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(items, 10));
            for (ks ksVar : items) {
                kotlin.jvm.internal.o.d(ksVar);
                arrayList2.add(new yj3.d(ksVar));
            }
            arrayList.addAll(arrayList2);
            if (!arrayList.isEmpty()) {
                RecyclerView recyclerView = a1Var.f146911w;
                if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                    adapter.notifyDataSetChanged();
                }
                RecyclerView recyclerView2 = a1Var.f146911w;
                pj3.d dVar = a1Var.F;
                if (dVar != null && (aVar = ((e) dVar).f146936a.f146947o) != null) {
                    aVar.m(recyclerView2);
                }
                a1Var.t();
            }
        }
        return oh5.f0.f319900a;
    }
}
