package com.tencent.mm.pluginsdk.ui.chat;

import android.net.Uri;

/* loaded from: classes7.dex */
public class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Uri f179887d;

    /* renamed from: e */
    public final /* synthetic */ c1 f179888e;

    public b1(c1 c1Var, Uri uri) {
        this.f179888e = c1Var;
        this.f179887d = uri;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            String strH0 = com.tencent.mm.sdk.platformtools.x.h0(this.f179888e.f179915a, this.f179887d);
            if (com.tencent.mm.vfs.w6.l(strH0) > ho.c.j()) {
                return;
            }
            if (strH0 == null) {
                strH0 = this.f179887d.toString();
            }
            if (strH0.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "imgPath is null", null);
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).B(new a1(this, strH0));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "Exception %s", e16);
        }
    }
}
