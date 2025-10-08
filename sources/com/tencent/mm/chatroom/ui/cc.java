package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class cc implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f61175d;

    /* renamed from: e */
    public final /* synthetic */ TransferRoomOwnerUI f61176e;

    public cc(TransferRoomOwnerUI transferRoomOwnerUI, String str) {
        this.f61176e = transferRoomOwnerUI;
        this.f61175d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.modelbase.n1 c0Var;
        TransferRoomOwnerUI transferRoomOwnerUI = this.f61176e;
        boolean zH4 = com.tencent.mm.storage.d3.h4(transferRoomOwnerUI.f61039p);
        String str = this.f61175d;
        if (zH4) {
            o60.b0 b0Var = (o60.b0) bv4.n0.c(o60.b0.class);
            String str2 = transferRoomOwnerUI.f61039p;
            ((n60.k) b0Var).getClass();
            c0Var = new ox0.g0(str2, str);
        } else {
            c0Var = new km.c0(transferRoomOwnerUI.f61039p, str);
        }
        rg0.j1.n().f345592b.g(c0Var);
        TransferRoomOwnerUI transferRoomOwnerUI2 = this.f61176e;
        transferRoomOwnerUI2.f61066w = tw4.e1.P(transferRoomOwnerUI2, transferRoomOwnerUI2.getString(R.string.yv), transferRoomOwnerUI.getString(R.string.i6r), true, false, null);
    }
}
