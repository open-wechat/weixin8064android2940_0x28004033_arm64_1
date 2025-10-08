package com.tencent.mm.chatroom.ui;

import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class x8 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ LinkedList f61620a;

    /* renamed from: b */
    public final /* synthetic */ SeeRoomManagerUI f61621b;

    public x8(SeeRoomManagerUI seeRoomManagerUI, LinkedList linkedList) {
        this.f61621b = seeRoomManagerUI;
        this.f61620a = linkedList;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        SeeRoomManagerUI seeRoomManagerUI = this.f61621b;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = seeRoomManagerUI.f60994i;
        if (r3Var != null && r3Var.isShowing()) {
            seeRoomManagerUI.f60994i.dismiss();
        }
        tl.a aVarB = tl.a.b(fVar.f66522c);
        if (aVarB != null) {
            aVarB.c(seeRoomManagerUI, null, null);
        } else if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            SeeRoomManagerUI.K6(seeRoomManagerUI, this.f61620a);
            seeRoomManagerUI.f60993h.notifyDataSetChanged();
        } else if (fVar.f66524e.getType() == 3677) {
            Object[] objArr = new Object[4];
            objArr[0] = 774;
            objArr[1] = Integer.valueOf(fVar.f66521b);
            objArr[2] = Integer.valueOf(fVar.f66520a);
            String str = fVar.f66522c;
            if (str == null) {
                str = "";
            }
            objArr[3] = str;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeRoomManagerUI", "scene type:%s errCode:%s, errType:%s, errMsg:%s", objArr);
            tw4.e1.r(seeRoomManagerUI.getContext(), seeRoomManagerUI.getString(R.string.bo6), seeRoomManagerUI.getString(R.string.yv));
        }
        return null;
    }
}
