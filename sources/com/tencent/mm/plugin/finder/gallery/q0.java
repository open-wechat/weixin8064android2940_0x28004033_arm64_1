package com.tencent.mm.plugin.finder.gallery;

import androidx.recyclerview.widget.RecyclerView;
import c75.w0;
import c75.x0;
import c75.y0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class q0 implements y0 {

    /* renamed from: a */
    public final /* synthetic */ r0 f105565a;

    public q0(r0 r0Var) {
        this.f105565a = r0Var;
    }

    @Override // c75.y0
    public void a(RecyclerView recyclerView, w0 wxRVData) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(wxRVData, "wxRVData");
        int i16 = wxRVData.f20462a;
        if (i16 == 0 || i16 == 8) {
            r0 r0Var = this.f105565a;
            if (!r0Var.f105568u) {
                r0Var.f105568u = true;
                return;
            }
            Iterator it = wxRVData.f20467f.iterator();
            while (it.hasNext()) {
                c75.c cVar = ((x0) it.next()).f20472a;
                if (cVar instanceof BaseFinderFeed) {
                    b0.f105516a.d(cVar.getItemId(), r0Var.f105567t, -1, "");
                }
            }
        }
    }
}
