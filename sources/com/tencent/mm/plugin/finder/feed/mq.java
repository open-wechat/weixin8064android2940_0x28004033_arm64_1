package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class mq implements c75.y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nq f102652a;

    public mq(nq nqVar) {
        this.f102652a = nqVar;
    }

    @Override // c75.y0
    public void a(RecyclerView recyclerView, c75.w0 wxRVData) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(wxRVData, "wxRVData");
        int i16 = wxRVData.f20462a;
        if (i16 == 0 || i16 == 8) {
            nq nqVar = this.f102652a;
            if (!nqVar.f102722u) {
                nqVar.f102722u = true;
                return;
            }
            Iterator it = wxRVData.f20467f.iterator();
            while (it.hasNext()) {
                boolean z16 = ((c75.x0) it.next()).f20472a instanceof BaseFinderFeed;
            }
        }
    }
}
