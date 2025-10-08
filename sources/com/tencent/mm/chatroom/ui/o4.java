package com.tencent.mm.chatroom.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class o4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ModRemarkRoomNameUI f61431d;

    public o4(ModRemarkRoomNameUI modRemarkRoomNameUI) {
        this.f61431d = modRemarkRoomNameUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/ModRemarkRoomNameUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ModRemarkRoomNameUI modRemarkRoomNameUI = this.f61431d;
        int i16 = modRemarkRoomNameUI.f60895q;
        if (i16 != 1) {
            if (i16 == 2) {
                String strO = com.tencent.mm.sdk.platformtools.x8.o(modRemarkRoomNameUI.f60886e.getText().toString().trim());
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(modRemarkRoomNameUI.f60894p, true);
                com.tencent.mm.roomsdk.model.factory.a aVarP = ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(modRemarkRoomNameUI.f60894p).p(modRemarkRoomNameUI.f60894p, strO);
                aVarP.f181771d = new s4(modRemarkRoomNameUI, d3VarN, strO, aVarP);
                if (com.tencent.mm.sdk.platformtools.x8.K0(strO) || !strO.equals(d3VarN.S0())) {
                    aVarP.c(modRemarkRoomNameUI.getContext(), modRemarkRoomNameUI.getString(R.string.yv), modRemarkRoomNameUI.getString(R.string.bcr), false, false, null);
                } else {
                    tw4.e1.t(modRemarkRoomNameUI, modRemarkRoomNameUI.getString(R.string.i45), "", new j4(modRemarkRoomNameUI, aVarP), null);
                }
            } else if (i16 == 3) {
                String strO2 = com.tencent.mm.sdk.platformtools.x8.o(modRemarkRoomNameUI.f60886e.getText().toString().trim());
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 4L, 1L, true);
                com.tencent.mm.roomsdk.model.factory.a aVarN = ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(modRemarkRoomNameUI.f60894p).n(modRemarkRoomNameUI.f60894p, nt0.w1.s(), strO2 != null ? strO2 : "");
                aVarN.f181771d = new r4(modRemarkRoomNameUI, strO2, aVarN);
                aVarN.c(modRemarkRoomNameUI, modRemarkRoomNameUI.getString(R.string.yv), modRemarkRoomNameUI.getString(R.string.bcr), false, false, null);
            }
        } else {
            String strO3 = com.tencent.mm.sdk.platformtools.x8.o(modRemarkRoomNameUI.f60886e.getText().toString().trim());
            com.tencent.mm.roomsdk.model.factory.a aVarI = ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(modRemarkRoomNameUI.f60894p).i(modRemarkRoomNameUI.f60894p, strO3);
            aVarI.f181771d = new q4(modRemarkRoomNameUI, strO3, aVarI);
            aVarI.c(modRemarkRoomNameUI.getContext(), modRemarkRoomNameUI.getString(R.string.yv), modRemarkRoomNameUI.getString(R.string.bcr), false, false, null);
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/ModRemarkRoomNameUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
