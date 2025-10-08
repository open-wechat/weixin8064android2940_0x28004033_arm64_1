package com.tencent.mm.plugin.music.model.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Looper;
import bv4.n0;
import ca3.t;
import ca3.z;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.music.player.base.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.unit_rc.BaseObjectDef;
import da3.b1;
import dl.ik;
import do5.n;
import f74.k8;
import o74.r;
import urgen.ur_2BA9.UR_C8FE;
import vj.i9;

/* loaded from: classes9.dex */
public class b extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ e f141817a;

    public b(e eVar) {
        this.f141817a = eVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || x8.K0(intent.getAction())) {
            return;
        }
        String stringExtra = intent.getStringExtra("mm_music_notification_action_key");
        if (x8.K0(stringExtra)) {
            m2.e("MicroMsg.Music.MMMusicNotification", "action is null, err, return", null);
            return;
        }
        m2.j("MicroMsg.Music.MMMusicNotification", "action:%s", stringExtra);
        l lVarA = t.g().a();
        i9 i9Var = (i9) n0.c(i9.class);
        if (lVarA == null) {
            m2.e("MicroMsg.Music.MMMusicNotification", "musicPlayer is null, return", null);
            return;
        }
        ia3.a aVarZ = ((z) ((ca3.i) ka3.b.c(ca3.i.class))).z();
        if (aVarZ == null) {
            m2.e("MicroMsg.Music.MMMusicNotification", "music is null, return", null);
            return;
        }
        boolean zEquals = stringExtra.equals("mm_music_notification_action_play");
        e eVar = this.f141817a;
        if (zEquals) {
            lVarA.resume();
            Bundle bundle = eVar.f141823b;
            if (bundle != null) {
                b1.f209430b.z2(bundle);
            }
            ha3.c.c(2, aVarZ);
            return;
        }
        if (stringExtra.equals("mm_music_notification_action_pause")) {
            lVarA.b();
            pa3.b bVarK = t.k();
            bVarK.getClass();
            m2.j("MicroMsg.Music.MusicAudioFocusHelper", "abandonFocus", null);
            AudioManager audioManager = bVarK.f326164a;
            if (audioManager != null) {
                audioManager.abandonAudioFocus(bVarK.f326165b);
            }
            ha3.c.c(3, aVarZ);
            return;
        }
        if (stringExtra.equals("mm_music_notification_action_pre")) {
            if (aVarZ.field_musicType == 11) {
                Bundle bundle2 = eVar.f141823b;
                if (bundle2 != null) {
                    b1.f209430b.z2(bundle2);
                }
                t.g().m(true);
            } else if (aVarZ.f268923d2 || ((z) ((ca3.i) ka3.b.c(ca3.i.class))).f21337c == 2) {
                MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
                ik ikVar = musicPlayerEvent.f51857g;
                ikVar.f213155a = 17;
                ikVar.f213159e = "";
                musicPlayerEvent.b(Looper.getMainLooper());
                if (aVarZ.f268923d2) {
                    ((k8) i9Var).getClass();
                    BaseObjectDef baseObjectDefH0 = r.f317237d.h0();
                    if (baseObjectDefH0 != null) {
                        ((n) baseObjectDefH0).G0();
                    }
                } else {
                    ((z) ((ca3.i) ka3.b.c(ca3.i.class))).D();
                }
            } else {
                lVarA.c(0);
                lVarA.resume();
            }
            eVar.c(aVarZ, 13, lVarA.e());
            ha3.c.c(1, aVarZ);
            return;
        }
        if (!stringExtra.equals("mm_music_notification_action_next")) {
            if (stringExtra.equals("mm_music_notification_action_close")) {
                x3.h(eVar.f141827f);
                if (aVarZ.f268923d2) {
                    ((k8) i9Var).Zb();
                } else {
                    lVarA.stopPlay();
                }
                ha3.c.c(5, aVarZ);
                return;
            }
            return;
        }
        if (aVarZ.field_musicType == 11) {
            Bundle bundle3 = eVar.f141823b;
            if (bundle3 != null) {
                b1.f209430b.z2(bundle3);
            }
            t.g().m(true);
        } else if (aVarZ.f268923d2 || ((z) ((ca3.i) ka3.b.c(ca3.i.class))).f21337c == 2) {
            MusicPlayerEvent musicPlayerEvent2 = new MusicPlayerEvent();
            ik ikVar2 = musicPlayerEvent2.f51857g;
            ikVar2.f213155a = 16;
            ikVar2.f213159e = "";
            musicPlayerEvent2.b(Looper.getMainLooper());
            if (aVarZ.f268923d2) {
                ((k8) i9Var).getClass();
                BaseObjectDef baseObjectDefH02 = r.f317237d.h0();
                if (baseObjectDefH02 != null) {
                    UR_C8FE.UR_D25D(((n) baseObjectDefH02).getCppPointer());
                }
            } else {
                ((z) ((ca3.i) ka3.b.c(ca3.i.class))).C();
            }
        } else {
            lVarA.c(0);
            lVarA.resume();
        }
        eVar.c(aVarZ, 14, lVarA.e());
        ha3.c.c(4, aVarZ);
    }
}
