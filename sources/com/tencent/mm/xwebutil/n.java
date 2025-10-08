package com.tencent.mm.xwebutil;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;

/* loaded from: classes6.dex */
public class n extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f201483a;

    public n(String str) {
        this.f201483a = str;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean z16;
        String action;
        if (intent == null || (action = intent.getAction()) == null || action.isEmpty()) {
            z16 = false;
        } else {
            if ("android.intent.action.HEADSET_PLUG".equals(action) && intent.hasExtra("state") && intent.getIntExtra("state", 2) == 0) {
                m2.j("XFilesAudioPlayerLogic", "isEarPhoneDisconnect ACTION_HEADSET_PLUG", null);
            } else if ("android.media.AUDIO_BECOMING_NOISY".equals(action)) {
                m2.j("XFilesAudioPlayerLogic", "isEarPhoneDisconnect ACTION_AUDIO_BECOMING_NOISY", null);
            } else {
                if ("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED".equals(action) && intent.hasExtra("android.bluetooth.profile.extra.STATE") && intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1) == 0) {
                    m2.j("XFilesAudioPlayerLogic", "isEarPhoneDisconnect ACTION_CONNECTION_STATE_CHANGED", null);
                }
                z16 = false;
            }
            z16 = true;
        }
        if (z16) {
            if (!q.b(this.f201483a)) {
                m2.e("XFilesAudioPlayerLogic", "broadcastReceiver onReceive, sCurrentParams invalid", null);
                return;
            }
            ITPPlayer iTPPlayer = q.f201492a.f201502h;
            if (iTPPlayer == null) {
                m2.e("XFilesAudioPlayerLogic", "broadcastReceiver onReceive, tpPlayer invalid", null);
                return;
            }
            try {
                m2.j("XFilesAudioPlayerLogic", "broadcastReceiver earphone disconnect, try pause", null);
                if (iTPPlayer.getCurrentState() == 5) {
                    iTPPlayer.pause();
                }
            } catch (Throwable th6) {
                m2.e("XFilesAudioPlayerLogic", "broadcastReceiver pause error: " + th6.getMessage(), null);
                q.d("broadcastReceiver pause error ", th6);
            }
        }
    }
}
