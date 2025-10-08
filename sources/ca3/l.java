package ca3;

import bv4.n0;
import com.tencent.mm.autogen.events.MusicActionEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.qqmusic.mediaplayer.CommonPlayer;
import com.tencent.tav.core.AssetExtension;
import dl.fk;
import dl.gk;
import java.util.List;
import nt0.i7;
import rg0.j1;

/* loaded from: classes9.dex */
public class l extends com.tencent.mm.sdk.event.n {
    public l() {
        super(0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        iv0.r rVar;
        iv0.o oVarA;
        iv0.r rVar2;
        MusicActionEvent musicActionEvent = (MusicActionEvent) iEvent;
        ((rg0.c) ((i7) n0.c(i7.class))).getClass();
        if (j1.a()) {
            if (t.f21326g != null) {
                fk fkVar = musicActionEvent.f51854g;
                int i16 = fkVar.f212806a;
                if (i16 == 13) {
                    h hVar = (h) ka3.b.c(h.class);
                    if (hVar != null) {
                        iv0.p pVar = fkVar.f212813h;
                        ha3.e eVar = (ha3.e) hVar;
                        m2.j("MicroMsg.Music.MusicWechatReportService", "reportMusicPlayerTime", null);
                        if (pVar != null) {
                            m2.j("MicroMsg.Music.MusicWechatReportService", "MusicReportInfo h5CurrentMusicIDOfReport:%s, h5ReportListIDOfReport:%s", pVar.f272604a, pVar.f272605b);
                        }
                        iv0.r rVarJ = t.g().j();
                        if (t.g().a().i() && rVarJ != null && rVarJ.f272607d == 10) {
                            eVar.f260263d = pVar;
                            m2.j("MicroMsg.Music.MusicWechatReportService", "H5 music is playing, not report first", null);
                        } else {
                            eVar.f260263d = pVar;
                            m2.j("MicroMsg.Music.MusicWechatReportService", "report music info", null);
                            eVar.A(null, 0L, 0L, 0L);
                        }
                    }
                } else if (i16 != 16) {
                    gk gkVar = musicActionEvent.f51855h;
                    switch (i16) {
                        case -3:
                            gkVar.f212933b = t.g().a().i();
                            break;
                        case -2:
                            gkVar.f212932a = t.g().j();
                            break;
                        case -1:
                            t.g().o();
                            break;
                        case 0:
                            t.g().n(fkVar.f212807b);
                            break;
                        case 1:
                            t.g().a().d();
                            break;
                        case 2:
                            t.g().a().resume();
                            break;
                        case 3:
                            t.g().f21327e.h(fkVar.f212807b);
                            break;
                        case 4:
                            t tVarG = t.g();
                            List list = fkVar.f212808c;
                            int i17 = fkVar.f212809d;
                            tVarG.getClass();
                            m2.j("MicroMsg.Music.MusicPlayerManager", "startPlayNewMusicList", null);
                            iv0.r rVarJ2 = tVarG.j();
                            iv0.r rVarT = tVarG.f21327e.t(list, i17);
                            if (rVarJ2 != null && rVarT != null && x8.D0(rVarJ2.f272608e, rVarT.f272608e) && (oVarA = iv0.m.a()) != null && AssetExtension.SCENE_PLAY.equals(oVarA.f272603e)) {
                                tVarG.f21322a.i();
                                ja3.t tVar = tVarG.f21323b;
                                if (tVar.i() && (rVar2 = tVar.f278970k) != null && rVar2.a(rVarT)) {
                                    m2.j("MicroMsg.Music.QQMusicPlayer", "updateCurrentMusicWrapper src:%s", tVar.f278976q);
                                    double d16 = rVarT.K;
                                    if (d16 > 0.0d && d16 != tVar.f278970k.K) {
                                        m2.j("MicroMsg.Music.QQMusicPlayer", "setPlaybackRate playbackRate:%f", Double.valueOf(d16));
                                        tVar.B((float) rVarT.K);
                                        tVar.f278970k.K = rVarT.K;
                                    }
                                    float f16 = rVarT.L;
                                    if (f16 >= 0.0f && f16 != tVar.f278970k.L) {
                                        m2.j("MicroMsg.Music.QQMusicPlayer", "setVolume volume:%f", Float.valueOf(f16));
                                        float f17 = rVarT.L;
                                        CommonPlayer commonPlayer = tVar.f278971l;
                                        if (commonPlayer != null && f17 >= 0.0f) {
                                            commonPlayer.setVolume(f17, f17);
                                        }
                                        tVar.f278970k.L = rVarT.L;
                                    }
                                }
                                tVarG.f21324c.i();
                                tVarG.f21327e.o(rVarT);
                                break;
                            } else {
                                tVarG.h(rVarT);
                                break;
                            }
                            break;
                        case 5:
                            t.g().f21327e.u(fkVar.f212808c, fkVar.f212810e);
                            break;
                        case 6:
                            t tVarG2 = t.g();
                            iv0.r rVar3 = fkVar.f212807b;
                            tVarG2.getClass();
                            if (rVar3 != null) {
                                m2.j("MicroMsg.Music.MusicPlayerManager", "startMusicInList", null);
                                tVarG2.h(tVarG2.f21327e.v(rVar3));
                                break;
                            } else {
                                m2.j("MicroMsg.Music.MusicPlayerManager", "musicWrapper is null", null);
                                break;
                            }
                        case 7:
                            gkVar.f212933b = t.g().a().c(fkVar.f212811f);
                            break;
                        case 8:
                            gkVar.f212935d = t.g().a().f();
                            break;
                        case 9:
                            gkVar.f212933b = t.g().a().g();
                            break;
                        case 10:
                            gkVar.f212933b = t.g().a().h();
                            break;
                        case 11:
                            t.g().p(600000);
                            break;
                    }
                } else {
                    t tVarG3 = t.g();
                    iv0.r rVar4 = fkVar.f212807b;
                    tVarG3.f21322a.i();
                    ja3.t tVar2 = tVarG3.f21323b;
                    if (tVar2.i() && (rVar = tVar2.f278970k) != null && rVar.a(rVar4)) {
                        m2.j("MicroMsg.Music.QQMusicPlayer", "updateCurrentMusicWrapper src:%s", tVar2.f278976q);
                        double d17 = rVar4.K;
                        if (d17 > 0.0d && d17 != tVar2.f278970k.K) {
                            m2.j("MicroMsg.Music.QQMusicPlayer", "setPlaybackRate playbackRate:%f", Double.valueOf(d17));
                            tVar2.B((float) rVar4.K);
                            tVar2.f278970k.K = rVar4.K;
                        }
                        float f18 = rVar4.L;
                        if (f18 >= 0.0f && f18 != tVar2.f278970k.L) {
                            m2.j("MicroMsg.Music.QQMusicPlayer", "setVolume volume:%f", Float.valueOf(f18));
                            float f19 = rVar4.L;
                            CommonPlayer commonPlayer2 = tVar2.f278971l;
                            if (commonPlayer2 != null && f19 >= 0.0f) {
                                commonPlayer2.setVolume(f19, f19);
                            }
                            tVar2.f278970k.L = rVar4.L;
                        }
                    }
                    tVarG3.f21324c.i();
                    tVarG3.f21327e.o(rVar4);
                }
            } else {
                m2.e("MicroMsg.Music.MusicActionListener", "don't anything, must init MusicPlayerManager first with MusicLogic before!", null);
            }
        }
        return false;
    }
}
