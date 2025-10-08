package com.tencent.mm.plugin.music.ui;

import android.os.SystemClock;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class o0 extends wp4.c {

    /* renamed from: d */
    public final /* synthetic */ MusicMainUI f141954d;

    public o0(MusicMainUI musicMainUI, z zVar) {
        this.f141954d = musicMainUI;
    }

    @Override // wp4.c
    public void onRelease() {
    }

    @Override // wp4.c
    public void onShake(boolean z16) {
        m2.j("MicroMsg.Music.MusicMainUI", "shake %b", Boolean.valueOf(z16));
        MusicMainUI musicMainUI = this.f141954d;
        long j16 = musicMainUI.B;
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        if (jElapsedRealtime < 1200) {
            m2.j("MicroMsg.Music.MusicMainUI", "tryStartShake delay too short:" + jElapsedRealtime, null);
            return;
        }
        m2.s("MicroMsg.Music.MusicMainUI", "tryStartShake delay too enough:" + jElapsedRealtime, null);
        musicMainUI.B = SystemClock.elapsedRealtime();
        int i16 = musicMainUI.C + 1;
        musicMainUI.C = i16;
        if (i16 % 2 == 0) {
            ca3.i iVar = (ca3.i) ka3.b.c(ca3.i.class);
            int i17 = musicMainUI.f141896s;
            ca3.z zVar = (ca3.z) iVar;
            zVar.getClass();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(285L, 2L, 1L, false);
            if (zVar.f21337c != 1) {
                zVar.f21337c = 1;
                MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
                musicPlayerEvent.f51857g.f213155a = 5;
                musicPlayerEvent.e();
                ha3.c.f(2, 1, i17);
                return;
            }
            if (zVar.f21348n) {
                m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "already running get list", null);
                return;
            }
            zVar.f21337c = 2;
            if (((ArrayList) zVar.f21339e).size() <= 1) {
                ot4.d.b(new ca3.x(zVar, null), "music_get_list_task");
            } else {
                MusicPlayerEvent musicPlayerEvent2 = new MusicPlayerEvent();
                musicPlayerEvent2.f51857g.f213155a = 5;
                musicPlayerEvent2.e();
            }
            ha3.c.f(1, 2, i17);
        }
    }
}
