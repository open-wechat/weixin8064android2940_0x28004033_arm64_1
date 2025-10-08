package com.tencent.mm.plugin.profile.ui.tab;

import java.util.LinkedList;
import tw4.o4;
import wq4.yk;

/* loaded from: classes9.dex */
public final class t1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hg3.w f145331d;

    public t1(hg3.w wVar) {
        this.f145331d = wVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        yk ykVar;
        LinkedList linkedList;
        hg3.w wVar = this.f145331d;
        if (wVar == null || (ykVar = wVar.f261514d) == null || (linkedList = ykVar.f415289i) == null) {
            return;
        }
        int i16 = 0;
        for (Object obj : linkedList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            g4Var.f(i16, ((yk) obj).f415286f);
            i16 = i17;
        }
    }
}
