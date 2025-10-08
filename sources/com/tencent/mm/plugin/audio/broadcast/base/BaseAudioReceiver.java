package com.tencent.mm.plugin.audio.broadcast.base;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import jk.g;
import jt.s0;
import kotlin.Metadata;
import nf1.f;
import rg0.j1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/audio/broadcast/base/BaseAudioReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "plugin-audio_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class BaseAudioReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (j1.a()) {
            m2.j("MicroMsg.BaseAudioReceiver", "onReceive action[ ACTION_AUDIO_BECOMING_NOISY ] ", null);
            if (intent != null) {
                ((g) ((s0) n0.c(s0.class))).Na(intent);
            }
            f.f310832h.l(10);
        }
    }
}
