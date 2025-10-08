package com.tencent.mm.plugin.voip.widget;

import android.app.PendingIntent;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import eo.g0;

/* loaded from: classes6.dex */
public final /* synthetic */ class l$$a implements di5.l {
    @Override // di5.l
    public final Object invoke(Object obj) throws PendingIntent.CanceledException {
        Intent intent = (Intent) obj;
        intent.setFlags(268435456);
        try {
            PendingIntent.getActivity(a3.f181960a, 0, intent, g0.a(0)).send();
            return null;
        } catch (PendingIntent.CanceledException e16) {
            m2.n("MicroMsg.Voip.NewVoipSmallWindow", e16, "send pending intent error: %s", e16.getMessage());
            return null;
        }
    }
}
