package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.wl2;

/* loaded from: classes2.dex */
public final class r extends h42.d {

    /* renamed from: g */
    public final /* synthetic */ FinderContactSearchUI f118392g;

    public r(FinderContactSearchUI finderContactSearchUI) {
        this.f118392g = finderContactSearchUI;
    }

    @Override // h42.d
    public boolean l0() {
        return true;
    }

    @Override // h42.d
    public void n0(h42.a event) {
        h42.s sVar;
        int i16;
        int i17;
        kotlin.jvm.internal.o.g(event, "event");
        if (!(event instanceof h42.s) || (i16 = (sVar = (h42.s) event).f258967f) > (i17 = sVar.f258969h)) {
            return;
        }
        while (true) {
            FinderContactSearchUI finderContactSearchUI = this.f118392g;
            FinderContact finderContact = (FinderContact) ((wl2) finderContactSearchUI.f118080w.get(i16)).getCustom(0);
            FinderContactSearchUI.T6(finderContactSearchUI, finderContact != null ? finderContact.getUsername() : null, i16, 0, 4, null);
            if (i16 == i17) {
                return;
            } else {
                i16++;
            }
        }
    }
}
