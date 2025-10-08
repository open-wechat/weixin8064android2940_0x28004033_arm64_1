package com.tencent.mm.plugin.ting.playapp.basic.now_playing;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.session.MediaController;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.bc0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l84.b0;
import n84.a;
import n84.b;
import n84.c;
import n84.d;
import n84.e;
import n84.f;
import n84.t;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/ting/playapp/basic/now_playing/TingPlayAppBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TingPlayAppBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        MediaController.TransportControls transportControls;
        MediaController.TransportControls transportControls2;
        MediaController.TransportControls transportControls3;
        MediaController.TransportControls transportControls4;
        o.g(context, "context");
        o.g(intent, "intent");
        int intExtra = intent.getIntExtra("com.tencent.mm.ting.ActionCode", 0);
        m2.j("MicroMsg.TingPlayAppBroadcastReceiver", "onReceive:" + intExtra, null);
        if (intExtra == 1) {
            m2.j("MicroMsg.TingPlayAppBroadcastReceiver", "pre", null);
            b0.f296686a.a();
            MediaController mediaController = b0.f296688c;
            if (mediaController == null || (transportControls = mediaController.getTransportControls()) == null) {
                return;
            }
            transportControls.skipToPrevious();
            return;
        }
        if (intExtra == 2) {
            m2.j("MicroMsg.TingPlayAppBroadcastReceiver", "pause", null);
            b0.f296686a.a();
            MediaController mediaController2 = b0.f296688c;
            if (mediaController2 == null || (transportControls2 = mediaController2.getTransportControls()) == null) {
                return;
            }
            transportControls2.pause();
            return;
        }
        if (intExtra == 3) {
            m2.j("MicroMsg.TingPlayAppBroadcastReceiver", "next", null);
            b0.f296686a.a();
            MediaController mediaController3 = b0.f296688c;
            if (mediaController3 == null || (transportControls3 = mediaController3.getTransportControls()) == null) {
                return;
            }
            transportControls3.skipToNext();
            return;
        }
        if (intExtra == 4) {
            m2.j("MicroMsg.TingPlayAppBroadcastReceiver", "resume", null);
            b0.f296686a.a();
            MediaController mediaController4 = b0.f296688c;
            if (mediaController4 == null || (transportControls4 = mediaController4.getTransportControls()) == null) {
                return;
            }
            transportControls4.play();
            return;
        }
        if (intExtra != 5) {
            return;
        }
        int intExtra2 = intent.getIntExtra("com.tent.mm.ting.PlayAppId", -1);
        m2.j("MicroMsg.TingPlayAppBroadcastReceiver", "enter " + intExtra2, null);
        bc0 bc0VarA = bc0.a(intExtra2);
        if (bc0VarA != null) {
            int iOrdinal = bc0VarA.ordinal();
            (iOrdinal != 0 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 7 ? iOrdinal != 8 ? iOrdinal != 9 ? c.f309406a : e.f309408a : t.f309424a : d.f309407a : b.f309405a : f.f309409a : a.f309404a).r();
        }
    }
}
