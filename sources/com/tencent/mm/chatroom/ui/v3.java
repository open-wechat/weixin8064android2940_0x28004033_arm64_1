package com.tencent.mm.chatroom.ui;

import wq4.xg5;

/* loaded from: classes4.dex */
public class v3 implements r53.x2 {

    /* renamed from: a */
    public final /* synthetic */ w3 f61575a;

    public v3(w3 w3Var) {
        this.f61575a = w3Var;
    }

    @Override // r53.x2
    public void a(boolean z16, String str, String str2) {
        if (z16) {
            w3 w3Var = this.f61575a;
            xg5 xg5Var = w3Var.f61596f.f60857n;
            if (xg5Var == null || com.tencent.mm.sdk.platformtools.x8.L0(xg5Var.f414321e)) {
                return;
            }
            r3.f414320d--;
            try {
                w3Var.f61596f.f60857n.f414321e.removeFirst();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ManageChatroomUI", e16.getMessage(), null);
            }
            ManageChatroomUI.M6(w3Var.f61596f);
        }
    }
}
