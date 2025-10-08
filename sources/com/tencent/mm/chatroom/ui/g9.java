package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class g9 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f61258d;

    /* renamed from: e */
    public final /* synthetic */ i9 f61259e;

    public g9(i9 i9Var, int i16) {
        this.f61259e = i9Var;
        this.f61258d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SeeRoomMemberUI seeRoomMemberUI = this.f61259e.f61298d;
        s9 s9Var = seeRoomMemberUI.f60997f;
        int i17 = this.f61258d;
        if (s9Var.getItem(i17).f61437a == 1) {
            String strH1 = seeRoomMemberUI.f60997f.getItem(i17).f61438b.h1();
            String str = (String) rg0.j1.u().d().l(2, null);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str == null) {
                str = "";
            }
            if (str.equals(strH1)) {
                tw4.e1.i(seeRoomMemberUI.getContext(), R.string.i4t, R.string.yv);
            } else {
                seeRoomMemberUI.K6(strH1);
            }
        }
    }
}
