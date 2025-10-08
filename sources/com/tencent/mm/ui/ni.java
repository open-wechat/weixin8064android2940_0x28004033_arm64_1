package com.tencent.mm.ui;

import com.tencent.mm.R;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes7.dex */
public class ni implements e10.n {

    /* renamed from: a */
    public final /* synthetic */ SingleChatInfoUI f196259a;

    public ni(SingleChatInfoUI singleChatInfoUI) {
        this.f196259a = singleChatInfoUI;
    }

    @Override // e10.n
    public void a(boolean z16) {
        SingleChatInfoUI singleChatInfoUI = this.f196259a;
        if (!z16) {
            singleChatInfoUI.f185485m.Z(false);
            return;
        }
        ((xr2.l0) ((vr2.e) bv4.n0.c(vr2.e.class))).Ma(singleChatInfoUI.f185481f.h1());
        singleChatInfoUI.f185485m.P(singleChatInfoUI.getResources().getString(R.string.feu, new SimpleDateFormat("HH:mm").format(new Date(((xr2.l0) ((vr2.e) bv4.n0.c(vr2.e.class))).da(singleChatInfoUI.f185481f.h1())))));
    }
}
