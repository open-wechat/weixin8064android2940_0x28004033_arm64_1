package com.tencent.mm.plugin.finder.search;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.storage.hd0;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes2.dex */
public final class b0 implements hd0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderContactSearchUI f118193a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f118194b;

    public b0(FinderContactSearchUI finderContactSearchUI, int i16) {
        this.f118193a = finderContactSearchUI;
        this.f118194b = i16;
    }

    @Override // com.tencent.mm.plugin.finder.storage.hd0
    public void a(boolean z16) {
        FinderContactSearchUI finderContactSearchUI = this.f118193a;
        if (!z16) {
            u7.makeText(finderContactSearchUI.getContext(), StateEvent.ProcessResult.FAILED, 0).show();
            return;
        }
        ArrayList arrayList = finderContactSearchUI.f118080w;
        int i16 = this.f118194b;
        arrayList.remove(i16);
        RecyclerView recyclerView = finderContactSearchUI.F;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyItemRemoved(i16);
        }
    }
}
