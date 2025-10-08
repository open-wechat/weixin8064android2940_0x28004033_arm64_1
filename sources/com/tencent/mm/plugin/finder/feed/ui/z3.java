package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;

/* loaded from: classes2.dex */
public final class z3 extends s65.o3 {

    /* renamed from: a */
    public boolean f104950a = true;

    /* renamed from: b */
    public final /* synthetic */ FinderGallerySearchUI f104951b;

    public z3(FinderGallerySearchUI finderGallerySearchUI) {
        this.f104951b = finderGallerySearchUI;
    }

    @Override // s65.o3
    public void a(int i16) {
        if (!this.f104950a || i16 <= 0) {
            return;
        }
        FinderGallerySearchUI activity = this.f104951b;
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(jz.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        h42.n nVarM3 = ((jz) c1VarA).M3(-1);
        if (nVarM3 != null) {
            h42.h hVar = new h42.h(nVarM3);
            RecyclerView recyclerView = activity.C;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            hVar.onScrollStateChanged(recyclerView, 5);
        }
        this.f104950a = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0146  */
    @Override // s65.o3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(int r27) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.z3.b(int):void");
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        com.tencent.mm.sdk.platformtools.m2.j(this.f104951b.f103441q, "onLoadMoreEnd", null);
    }
}
