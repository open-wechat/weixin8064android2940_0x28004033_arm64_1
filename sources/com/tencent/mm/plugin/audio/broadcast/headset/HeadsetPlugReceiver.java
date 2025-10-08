package com.tencent.mm.plugin.audio.broadcast.headset;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import jk.g;
import jt.s0;
import kotlin.Metadata;
import nf1.e;
import nf1.f;
import rg0.j1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/audio/broadcast/headset/HeadsetPlugReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "plugin-audio_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class HeadsetPlugReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public int f86951a = -1;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (j1.a()) {
            int intExtra = intent != null ? intent.getIntExtra("state", -1) : 0;
            m2.j("MicroMsg.HeadsetPlugReceiver", "onReceive action[ HEADSET_PLUG ] state = %s,mic = %s", Integer.valueOf(intExtra), Integer.valueOf(intent != null ? intent.getIntExtra("microphone", -1) : 0));
            if (intent != null) {
                ((g) ((s0) n0.c(s0.class))).Na(intent);
            }
            int i16 = this.f86951a;
            if (i16 == -1 || i16 != intExtra) {
                this.f86951a = intExtra;
                boolean z16 = intExtra != 0;
                e eVar = f.f310832h;
                if (z16) {
                    eVar.l(8);
                } else {
                    eVar.l(9);
                }
            }
        }
    }
}
