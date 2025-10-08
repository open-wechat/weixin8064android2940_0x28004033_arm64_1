package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.ui.MMActivity;
import wq4.al2;

/* loaded from: classes2.dex */
public interface j8 {
    static /* synthetic */ void V3(j8 j8Var, BaseFinderFeed baseFinderFeed, boolean z16, int i16, al2 al2Var, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFollow");
        }
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        if ((i17 & 8) != 0) {
            al2Var = null;
        }
        j8Var.S0(baseFinderFeed, z16, i16, al2Var);
    }

    /* renamed from: F1 */
    xm2.j7 getP();

    tw4.s4 F2(com.tencent.mm.ui.widget.dialog.i1 i1Var, BaseFinderFeed baseFinderFeed, int i16, c75.s0 s0Var);

    tw4.o4 N3(BaseFinderFeed baseFinderFeed, com.tencent.mm.ui.widget.dialog.i1 i1Var, c75.s0 s0Var);

    void S0(BaseFinderFeed baseFinderFeed, boolean z16, int i16, al2 al2Var);

    default String W1(BaseFinderFeed baseFinderFeed) {
        return "";
    }

    tw4.o4 Y(BaseFinderFeed baseFinderFeed, com.tencent.mm.ui.widget.dialog.i1 i1Var);

    /* renamed from: Z1 */
    androidx.recyclerview.widget.v2 getD();

    boolean b0();

    com.tencent.mm.plugin.finder.view.s4 c2();

    void f5(BaseFinderFeed baseFinderFeed, boolean z16, boolean z17, int i16, boolean z18);

    void g3(FinderItem finderItem, boolean z16, c75.s0 s0Var, int i16);

    /* renamed from: getActivity */
    MMActivity getF115726d();

    tw4.t4 j4(BaseFinderFeed baseFinderFeed, int i16, c75.s0 s0Var, di5.a aVar);

    tw4.t4 q0(BaseFinderFeed baseFinderFeed, c75.s0 s0Var);

    tw4.r4 q6(BaseFinderFeed baseFinderFeed, com.tencent.mm.ui.widget.dialog.i1 i1Var);

    tw4.o4 t1(BaseFinderFeed baseFinderFeed, com.tencent.mm.ui.widget.dialog.i1 i1Var);

    void w0(BaseFinderFeed baseFinderFeed);

    default boolean w3() {
        return false;
    }

    default boolean w5() {
        return false;
    }

    tw4.o4 y4(BaseFinderFeed baseFinderFeed, com.tencent.mm.ui.widget.dialog.i1 i1Var, int i16);
}
