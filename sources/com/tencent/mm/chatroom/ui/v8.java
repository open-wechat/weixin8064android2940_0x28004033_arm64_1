package com.tencent.mm.chatroom.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class v8 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ LinkedList f61583a;

    /* renamed from: b */
    public final /* synthetic */ SeeRoomManagerUI f61584b;

    public v8(SeeRoomManagerUI seeRoomManagerUI, LinkedList linkedList) {
        this.f61584b = seeRoomManagerUI;
        this.f61583a = linkedList;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        SeeRoomManagerUI seeRoomManagerUI = this.f61584b;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = seeRoomManagerUI.f60994i;
        if (r3Var != null && r3Var.isShowing()) {
            seeRoomManagerUI.f60994i.dismiss();
        }
        tl.a aVarB = tl.a.b(fVar.f66522c);
        if (aVarB != null) {
            aVarB.c(seeRoomManagerUI, null, null);
        } else if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            SeeRoomManagerUI.L6(seeRoomManagerUI, this.f61583a);
            seeRoomManagerUI.f60993h.notifyDataSetChanged();
        } else if (fVar.f66524e.getType() == 776) {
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
            AppCompatActivity context = seeRoomManagerUI.getContext();
            String str2 = fVar.f66522c;
            String string = seeRoomManagerUI.getString(R.string.d0);
            if (str2 == null) {
                str2 = string;
            }
            tw4.e1.r(context, str2, seeRoomManagerUI.getString(R.string.yv));
        }
        return null;
    }
}
