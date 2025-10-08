package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;

/* loaded from: classes2.dex */
public final class x3 implements c75.y0 {

    /* renamed from: a */
    public final /* synthetic */ FinderGallerySearchUI f104875a;

    public x3(FinderGallerySearchUI finderGallerySearchUI) {
        this.f104875a = finderGallerySearchUI;
    }

    @Override // c75.y0
    public void a(RecyclerView recyclerView, c75.w0 wxRVData) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(wxRVData, "wxRVData");
        int i16 = wxRVData.f20462a;
        if (i16 == 0 || i16 == 8) {
            int i17 = 0;
            for (Object obj : wxRVData.f20467f) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                c75.x0 x0Var = (c75.x0) obj;
                c75.c cVar = x0Var.f20472a;
                if (cVar instanceof BaseFinderFeed) {
                    String strT = ah0.v.t(cVar.getItemId());
                    int i19 = x0Var.f20474c;
                    FinderGallerySearchUI finderGallerySearchUI = this.f104875a;
                    finderGallerySearchUI.getClass();
                    bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    fk2.f3 f3Var = (fk2.f3) mVarC;
                    String str = finderGallerySearchUI.f103449y;
                    String str2 = finderGallerySearchUI.f103444t;
                    String str3 = ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230313d;
                    int i26 = finderGallerySearchUI.f103450z;
                    jz jzVar = (jz) d05.z.f207384a.a(finderGallerySearchUI).a(jz.class);
                    fk2.f3.mc(f3Var, str, str2, 2, 2, strT, i19, 3, 1, str3, 1, i26, jzVar != null ? jzVar.J3() : null, null, 0, 12288, null);
                    com.tencent.mm.plugin.finder.gallery.b0.f105516a.d(cVar.getItemId(), finderGallerySearchUI.f103440J, i18, finderGallerySearchUI.f103444t);
                }
                i17 = i18;
            }
        }
    }
}
