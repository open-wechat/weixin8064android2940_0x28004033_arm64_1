package com.tencent.mm.plugin.brandservice.ui.timeline;

import java.util.List;

/* loaded from: classes.dex */
public final class s implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f89139d;

    public s(List list) {
        this.f89139d = list;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        int i16 = 0;
        for (Object obj : this.f89139d) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            g4Var.t(i16, ((a) obj).f88674a, false);
            i16 = i17;
        }
    }
}
