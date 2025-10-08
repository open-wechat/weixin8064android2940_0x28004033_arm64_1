package com.tencent.mm.plugin.ting.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import b94.e2;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import f74.k8;
import f74.v4;
import gf5.ad0;
import gf5.cb0;
import gf5.kb0;
import gf5.vc0;
import gf5.xc0;
import gf5.yc0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import o74.r;
import pa0.m4;
import pa0.z2;
import vj.h9;
import vj.i9;
import vj.k9;
import vj.q8;
import x74.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/ting/notification/TingNotificationReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TingNotificationReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final /* synthetic */ int f164730a = 0;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        cb0 cb0VarB;
        o.g(context, "context");
        m2.j("MicroMsg.TingNotificationReceiver", "onReceive called", null);
        if (intent == null) {
            m2.e("MicroMsg.TingNotificationReceiver", "intent is null", null);
            return;
        }
        if (!o.b("com.tencent.mm.TingNotification", intent.getAction())) {
            m2.e("MicroMsg.TingNotificationReceiver", "intent.action is " + intent.getAction() + ", invalid", null);
            return;
        }
        String stringExtra = intent.getStringExtra("type");
        m2.j("MicroMsg.TingNotificationReceiver", "onReceive: type:" + stringExtra, null);
        if (o.b(stringExtra, "open_player")) {
            e2 e2VarH0 = r.f317237d.h0();
            if (e2VarH0 == null) {
                m2.j("MicroMsg.TingNotificationReceiver", "createPlayerIntent currentTaskId is null", null);
                return;
            }
            ad0 ad0VarD = v4.d(e2VarH0);
            if (ad0VarD != null && v4.b(e2VarH0).i()) {
                i9 i9Var = (i9) n0.c(i9.class);
                kb0 kb0VarB = ad0VarD.b();
                o.f(kb0VarB, "getPlayingItem(...)");
                yc0 yc0VarC = ad0VarD.c();
                ((k8) i9Var).gc(kb0VarB, (yc0VarC == null || (cb0VarB = yc0VarC.b()) == null) ? null : cb0VarB.b(), new e(null, 0, 1003, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null));
            }
            if (!((z2) ((q8) n0.c(q8.class))).sa() || !((m4) ((k9) n0.c(k9.class))).Ca()) {
                h9.f(((k8) ((i9) n0.c(i9.class))).Ka(), context, null, vc0.TingScene_SystemControl, null, null, 24, null);
                return;
            }
            m2.j("MicroMsg.TingNotificationReceiver", "enterTing from notification, gotoPlayer", null);
            i9 i9VarMa = ((m4) ((k9) n0.c(k9.class))).Ma();
            if (i9VarMa != null) {
                k8 k8Var = (k8) i9VarMa;
                h9 h9VarKa = k8Var.Ka();
                Context contextMa = k8Var.Ma();
                kb0 kb0VarHb = ((k8) ((i9) n0.c(i9.class))).Hb();
                vc0 vc0Var = vc0.TingScene_SystemControl;
                e eVar = new e(null, 0, 1003, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null);
                xc0 xc0VarJb = ((k8) ((i9) n0.c(i9.class))).Jb();
                h9.d(h9VarKa, contextMa, false, kb0VarHb, eVar, xc0VarJb != null ? xc0VarJb.b() : null, null, vc0Var, null, 128, null);
            }
        }
    }
}
