package com.tencent.mm.ui.chatting.viewitems;

import android.widget.PopupWindow;

/* loaded from: classes7.dex */
public class fb implements PopupWindow.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ nx4.c f191019d;

    /* renamed from: e */
    public final /* synthetic */ db f191020e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191021f;

    /* renamed from: g */
    public final /* synthetic */ lb f191022g;

    public fb(lb lbVar, nx4.c cVar, db dbVar, com.tencent.mm.storage.i8 i8Var) {
        this.f191022g = lbVar;
        this.f191019d = cVar;
        this.f191020e = dbVar;
        this.f191021f = i8Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f191019d.L(true);
        db dbVar = this.f191020e;
        o55.r rVar = dbVar.f190797e;
        nx4.c cVar = this.f191019d;
        lb lbVar = this.f191022g;
        pz4.n.e(rVar, cVar, lbVar.f191711w, lbVar.f191710v, 49, dbVar.f190798f.f342672n, this.f191021f.P0());
        dbVar.f190798f.f342672n = 1;
        lbVar.f191711w = -1;
        lbVar.f191710v = -1;
    }
}
