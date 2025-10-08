package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.k21;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class zg implements com.tencent.mm.ui.widget.dialog.z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k21 f105428a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f105429b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f105430c;

    public zg(k21 k21Var, String str, String str2) {
        this.f105428a = k21Var;
        this.f105429b = str;
        this.f105430c = str2;
    }

    @Override // com.tencent.mm.ui.widget.dialog.z0
    public final void onShow() {
        String username;
        String string;
        ah ahVar = ah.f100397a;
        yc2.n4 n4Var = yc2.n4.f434172e;
        k21 k21Var = this.f105428a;
        FinderContact finderContact = (FinderContact) k21Var.getCustom(3);
        if (finderContact == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        String str = this.f105429b;
        rv1 rv1Var = (rv1) k21Var.getCustom(1);
        ahVar.c(n4Var, username, 0L, 0, str, (rv1Var == null || (string = rv1Var.getString(4)) == null) ? "" : string, this.f105430c);
    }
}
