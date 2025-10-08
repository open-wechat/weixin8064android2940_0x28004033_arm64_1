package com.tencent.mm.plugin.card.ui.v3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import tw4.g4;
import tw4.o4;
import wq4.fr;

/* loaded from: classes4.dex */
public final class s1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f89991d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VipCardListUI f89992e;

    public s1(List list, VipCardListUI vipCardListUI) {
        this.f89991d = list;
        this.f89992e = vipCardListUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        int i16 = 0;
        for (Object obj : this.f89991d) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            fr frVar = (fr) obj;
            g4Var.add(0, i16, 1, frVar.f399314d);
            m2.j(this.f89992e.f89889m, "Icon menu content, index: " + i16 + ", wording: " + frVar.f399314d + ", jumpType:" + frVar.f399315e + ' ', null);
            i16 = i17;
        }
    }
}
