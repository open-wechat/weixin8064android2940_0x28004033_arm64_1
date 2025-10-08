package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class u implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f142655d;

    public u(c0 c0Var) {
        this.f142655d = c0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        c0 c0Var;
        MusicMvAlbumPreviewSelectedUIC$MvPreviewLiveList musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList;
        ArrayList arrayList;
        if (((qb3.o) obj).f335231a != qb3.p.f335235f || (musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList = (c0Var = this.f142655d).f142254g) == null || (arrayList = musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList.f143239o) == null) {
            return;
        }
        int i16 = 0;
        for (Object obj2 : arrayList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            if (((ab3.j) obj2).f2166i) {
                pb3.t0 t0Var = c0Var.f142255h;
                int iX = i16 + (t0Var != null ? t0Var.X() : 0);
                WxRecyclerView wxRecyclerViewB3 = c0.B3(c0Var);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(iX));
                Collections.reverse(arrayList2);
                ie0.a.d(wxRecyclerViewB3, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvAlbumPreviewSelectedUIC$onCreate$1$1$2", "onChanged", "(Lcom/tencent/mm/plugin/mvvmlist/datasource/MvvmListLoadData;)V", "Undefined", "smoothScrollToPosition", "(I)V");
                wxRecyclerViewB3.b1(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(wxRecyclerViewB3, "com/tencent/mm/plugin/mv/ui/uic/MusicMvAlbumPreviewSelectedUIC$onCreate$1$1$2", "onChanged", "(Lcom/tencent/mm/plugin/mvvmlist/datasource/MvvmListLoadData;)V", "Undefined", "smoothScrollToPosition", "(I)V");
            }
            i16 = i17;
        }
        if (!(!arrayList.isEmpty())) {
            c0.B3(c0Var).setVisibility(8);
            c0Var.C3().setEnabled(false);
            c0Var.C3().setText(c0Var.getActivity().getString(R.string.f46473ww));
            return;
        }
        c0.B3(c0Var).setVisibility(0);
        c0Var.C3().setEnabled(true);
        c0Var.C3().setText(c0Var.getActivity().getString(R.string.f46473ww) + '(' + arrayList.size() + ')');
    }
}
