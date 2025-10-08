package com.tencent.mm.plugin.multitalk.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.widget.RemoteViews;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modeltalkroom.MultiTalkGroup;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.multitalk.model.j1;
import com.tencent.mm.plugin.multitalk.model.o2;
import com.tencent.mm.plugin.multitalk.model.s1;
import com.tencent.mm.plugin.multitalk.model.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.x1;
import p53.u0;
import r53.i3;

/* loaded from: classes13.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MultiTalkGroup f141472d;

    /* renamed from: e */
    public final /* synthetic */ h f141473e;

    /* renamed from: f */
    public final /* synthetic */ Intent f141474f;

    public f(MultiTalkGroup multiTalkGroup, h hVar, Intent intent) {
        this.f141472d = multiTalkGroup;
        this.f141473e = hVar;
        this.f141474f = intent;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        MultiTalkGroup multiTalkGroup = this.f141472d;
        if (multiTalkGroup != null) {
            h hVar = this.f141473e;
            Intent intent = this.f141474f;
            a aVar = hVar.f141476w;
            if (aVar != null) {
                j1 j1Var = (j1) aVar;
                String strD = o2.d(multiTalkGroup);
                if (eo.h.b(28) || Build.VERSION.CODENAME.equals("Q")) {
                    v0 v0Var = j1Var.f141217a;
                    v0Var.f141380y0 = new s1(v0Var, multiTalkGroup, Boolean.FALSE);
                }
                String string = a3.f181964e.getString(R.string.h1x);
                intent.putExtra("Voip_User", strD);
                u0 u0Var = (u0) n0.c(u0.class);
                String strH1 = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(intent.getStringExtra("Voip_User"), true).h1();
                ((o53.a) u0Var).getClass();
                String strC = x1.c(strH1);
                RemoteViews remoteViews = new RemoteViews(a3.f181961b, R.layout.c32);
                remoteViews.setTextViewText(R.id.kg7, string);
                remoteViews.setTextViewText(R.id.kg0, strC);
                remoteViews.setImageViewResource(R.id.pjk, R.drawable.btt);
                remoteViews.setImageViewResource(R.id.kfq, R.drawable.btq);
                String str = strC + string;
                fb0.e eVar = (fb0.e) n0.c(fb0.e.class);
                Context context = a3.f181960a;
                if (x8.K0(po4.a.f329280b)) {
                    po4.a.f329280b = rg0.m.w().getString("voip_notify_channel_new_id", "voip_notify_channel_new_id");
                }
                ((eb0.a) eVar).da(context, "multitalk", ".ui.MultiTalkMainUI", intent, remoteViews, str, true, po4.a.f329280b, true);
            }
        }
    }
}
