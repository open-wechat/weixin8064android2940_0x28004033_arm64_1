package com.tencent.mm.ui.chatting.viewitems;

import android.widget.PopupWindow;

/* loaded from: classes7.dex */
public class nb implements PopupWindow.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ nx4.c f191865d;

    /* renamed from: e */
    public final /* synthetic */ db f191866e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191867f;

    /* renamed from: g */
    public final /* synthetic */ tb f191868g;

    public nb(tb tbVar, nx4.c cVar, db dbVar, com.tencent.mm.storage.i8 i8Var) {
        this.f191868g = tbVar;
        this.f191865d = cVar;
        this.f191866e = dbVar;
        this.f191867f = i8Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f191865d.L(true);
        db dbVar = this.f191866e;
        o55.r rVar = dbVar.f190797e;
        nx4.c cVar = this.f191865d;
        tb tbVar = this.f191868g;
        pz4.n.e(rVar, cVar, tbVar.f192654w, tbVar.f192653v, 49, dbVar.f190798f.f342672n, this.f191867f.P0());
        dbVar.f190798f.f342672n = 1;
        tbVar.f192654w = -1;
        tbVar.f192653v = -1;
    }
}
