package com.tencent.mm.plugin.finder.search;

import android.view.MenuItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.wl2;

/* loaded from: classes2.dex */
public final class c0 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ int f118203d;

    /* renamed from: e */
    public final /* synthetic */ FinderContactSearchUI f118204e;

    public c0(int i16, FinderContactSearchUI finderContactSearchUI) {
        this.f118203d = i16;
        this.f118204e = finderContactSearchUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        wl2 wl2Var;
        FinderContact finderContact;
        int i17 = this.f118203d;
        if (i17 >= 0) {
            FinderContactSearchUI finderContactSearchUI = this.f118204e;
            if (i17 >= finderContactSearchUI.f118080w.size() || (wl2Var = (wl2) finderContactSearchUI.f118080w.get(i17)) == null || (finderContact = (FinderContact) wl2Var.getCustom(0)) == null) {
                return;
            }
            new com.tencent.mm.plugin.finder.storage.r().d(finderContact, new b0(finderContactSearchUI, i17));
        }
    }
}
