package s82;

import com.tencent.liteav.audio.TXAudioEffectManager;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLiveBase;
import com.tencent.trtc.TRTCCloud;
import com.tencent.trtc.TRTCCloudDef;
import com.tencent.trtc.TXChorusMusicPlayer;
import com.tencent.wcdb.core.Database;
import ei0.v0;
import java.util.List;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import md2.j4;
import ph5.n0;
import r82.b0;
import r82.o2;
import wq4.b04;
import wq4.kx3;
import wq4.my3;
import wq4.nz3;
import wq4.pz3;
import wq4.sq1;

/* loaded from: classes14.dex */
public final class v implements p82.a, p82.c {

    /* renamed from: d */
    public final LiveRoomControllerStore f353800d;

    /* renamed from: e */
    public final tb2.e f353801e;

    /* renamed from: f */
    public final TRTCCloud f353802f;

    /* renamed from: g */
    public final x0 f353803g;

    /* renamed from: h */
    public final n92.a f353804h;

    /* renamed from: i */
    public p82.b f353805i;

    /* renamed from: m */
    public final u f353806m;

    /* renamed from: n */
    public int f353807n;

    /* renamed from: o */
    public long f353808o;

    /* renamed from: p */
    public long f353809p;

    /* renamed from: q */
    public TXChorusMusicPlayer.TXChorusRole f353810q;

    /* renamed from: r */
    public final w82.a f353811r;

    /* renamed from: s */
    public final w82.a f353812s;

    public v(LiveRoomControllerStore controllerStore, tb2.e buContext, TRTCCloud trtcCloud, x0 liveScope, n92.a singService) {
        kotlin.jvm.internal.o.g(controllerStore, "controllerStore");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(trtcCloud, "trtcCloud");
        kotlin.jvm.internal.o.g(liveScope, "liveScope");
        kotlin.jvm.internal.o.g(singService, "singService");
        this.f353800d = controllerStore;
        this.f353801e = buContext;
        this.f353802f = trtcCloud;
        this.f353803g = liveScope;
        this.f353804h = singService;
        this.f353806m = new u(this);
        w82.a bVar = ((ae2.j) buContext.a(ae2.j.class)).B3() == 2 ? new x82.b(oa.b.SCORE) : new x82.e();
        bVar.b((ae2.k) ((g3) ((ae2.e) buContext.a(ae2.e.class)).f2605p).getValue());
        bVar.a(new t(this));
        this.f353811r = bVar;
        w82.a bVar2 = ((ae2.j) buContext.a(ae2.j.class)).B3() == 2 ? new x82.b("ear") : new x82.e();
        bVar2.b((ae2.k) ((g3) ((ae2.e) buContext.a(ae2.e.class)).f2605p).getValue());
        this.f353812s = bVar2;
        kotlinx.coroutines.l.d(liveScope, null, null, new m(this, null), 3, null);
        kotlinx.coroutines.l.d(liveScope, null, null, new s(this, null), 3, null);
        kotlinx.coroutines.l.d(liveScope, null, null, new g(this, null), 3, null);
        kotlinx.coroutines.l.d(liveScope, null, null, new k(this, null), 3, null);
        kotlinx.coroutines.l.d(liveScope, null, null, new q(this, null), 3, null);
        kotlinx.coroutines.l.d(liveScope, null, null, new o(this, null), 3, null);
        kotlinx.coroutines.l.d(liveScope, null, null, new i(this, null), 3, null);
    }

    @Override // q82.b
    public void B1(String songUniqueId, long j16, long j17) {
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        if (k() && !j(songUniqueId)) {
            i();
        }
    }

    @Override // q82.b
    public void H(String songUniqueId, int i16) {
        v0 v0VarD3;
        gi0.e eVar;
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        m2.j("KTVSongPlayManager", "onPlayBGMStart, songUniqueId: " + songUniqueId + " errorCode: " + i16 + " cur: " + i() + " role: " + this.f353810q, null);
        if (k() && j(songUniqueId)) {
            tb2.e eVar2 = this.f353801e;
            ae2.i iVar = ((ae2.g) eVar2.a(ae2.g.class)).f2613n;
            if (iVar != null) {
                iVar.i(my3.LIVE_KTV_SING_STATE_SINGING, null);
            }
            ae2.i iVar2 = ((ae2.g) eVar2.a(ae2.g.class)).f2613n;
            if (iVar2 != null) {
                iVar2.j(0, 0, 0.0f, 0);
            }
            ae2.i iVar3 = ((ae2.g) eVar2.a(ae2.g.class)).f2613n;
            LiveRoomControllerStore liveRoomControllerStore = this.f353800d;
            if (iVar3 != null) {
                o2 o2Var = (o2) liveRoomControllerStore.controller(o2.class);
                iVar3.g((o2Var == null || (v0VarD3 = o2Var.D3()) == null || (eVar = v0VarD3.f221491m) == null) ? -1 : eVar.b());
            }
            kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
            d72.y.f208552a.i(liveRoomControllerStore, new q82.g(liveRoomControllerStore, songUniqueId, i16));
        }
    }

    @Override // q82.b
    public void X(String songUniqueId, long j16) {
        v0 v0VarD3;
        gi0.e eVar;
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        m2.j("KTVSongPlayManager", "onPlayBGMResumed, progressMs: " + j16 + " songUniqueId: " + songUniqueId + " cur: " + i() + " role: " + this.f353810q, null);
        if (k() && j(songUniqueId)) {
            tb2.e eVar2 = this.f353801e;
            ae2.i iVar = ((ae2.g) eVar2.a(ae2.g.class)).f2613n;
            LiveRoomControllerStore liveRoomControllerStore = this.f353800d;
            if (iVar != null) {
                o2 o2Var = (o2) liveRoomControllerStore.controller(o2.class);
                iVar.e((o2Var == null || (v0VarD3 = o2Var.D3()) == null || (eVar = v0VarD3.f221491m) == null) ? -1 : eVar.b());
            }
            ae2.i iVar2 = ((ae2.g) eVar2.a(ae2.g.class)).f2613n;
            if (iVar2 != null) {
                iVar2.i(my3.LIVE_KTV_SING_STATE_SINGING, null);
            }
            kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
            d72.y.f208552a.i(liveRoomControllerStore, new q82.f(liveRoomControllerStore, songUniqueId, j16));
        }
    }

    @Override // y82.a
    public void a(String songUniqueId, int i16) {
        ae2.i iVar;
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        m2.j("KTVSongPlayManager", "onSongInfoPaserCallback songUniqueId: " + songUniqueId + " totalSentence: " + i16 + ", role: " + this.f353810q, null);
        if (k() && j(songUniqueId) && (iVar = ((ae2.g) this.f353801e.a(ae2.g.class)).f2613n) != null) {
            iVar.f2633g = i16;
        }
    }

    @Override // y82.a
    public void b(String songUniqueId, int i16, int i17, float f16, int i18, float f17) {
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        m2.j("KTVSongPlayManager", "scoreLineResult, songUniqueId: " + songUniqueId + " curScore: " + i16 + " totalScore: " + i17 + " avgScore: " + f16 + " sentenceIndex: " + i18 + " cur: " + i() + ", role: " + this.f353810q, null);
        if (k() && j(songUniqueId)) {
            tb2.e eVar = this.f353801e;
            ae2.i iVar = ((ae2.g) eVar.a(ae2.g.class)).f2613n;
            if (iVar != null) {
                if (i16 < 85 && 70 <= i16) {
                    iVar.f2634h++;
                } else if (i16 >= 85) {
                    iVar.f2635i++;
                }
            }
            ae2.i iVar2 = ((ae2.g) eVar.a(ae2.g.class)).f2613n;
            if (iVar2 != null) {
                iVar2.j(i16, i17, f16, i18);
            }
        }
    }

    @Override // y82.a
    public void c(String songUniqueId) {
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        m2.j("KTVSongPlayManager", "notifySingSuccess songUniqueId: " + songUniqueId + ", role: " + this.f353810q, null);
        if (k() && j(songUniqueId)) {
            ((v82.f) this.f353801e.a(v82.f.class)).B3(songUniqueId, v82.b.f380203e, new e(this));
        }
    }

    @Override // y82.a
    public void d(String songUniqueId) {
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        m2.j("KTVSongPlayManager", "notifyFinishSing songUniqueId: " + songUniqueId + ", role: " + this.f353810q, null);
        if (k() && j(songUniqueId)) {
            ae2.i iVar = ((ae2.g) this.f353801e.a(ae2.g.class)).f2613n;
            if (iVar != null) {
                o2 o2Var = (o2) this.f353804h;
                o2Var.getClass();
                sq1 songInfo = iVar.f2627a;
                kotlin.jvm.internal.o.g(songInfo, "songInfo");
                ld2.u.d(o2Var, null, null, new b0(o2Var, songInfo, null, null), 3, null);
            }
            h("notifyFinishSing");
        }
    }

    @Override // y82.a
    public void e(String songUniqueId, int i16, boolean z16, float f16) {
        ae2.i iVar;
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        if (k()) {
            if (j4.f304079a.E()) {
                m2.j("KTVSongPlayManager", "hitGrove , grove: " + i16 + " hit: " + z16 + " timeStamp: " + f16 + " songUniqueId: " + songUniqueId + " cur: " + i(), null);
            }
            if (j(songUniqueId) && (iVar = ((ae2.g) this.f353801e.a(ae2.g.class)).f2613n) != null) {
                int i17 = (int) f16;
                synchronized (iVar.f2631e) {
                    nz3 nz3Var = iVar.f2631e;
                    nz3Var.f406155d = i16;
                    nz3Var.f406156e = i17;
                    nz3Var.f406157f = 20;
                    nz3Var.f406158g = z16;
                }
                synchronized (iVar.f2630d) {
                    iVar.f2630d.f406915d = i17;
                }
            }
        }
    }

    @Override // y82.a
    public void f(String songUniqueId) {
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        m2.j("KTVSongPlayManager", "notifyVoiceEnd songUniqueId: " + songUniqueId + ", role: " + this.f353810q, null);
        if (k() && j(songUniqueId)) {
            tb2.e eVar = this.f353801e;
            ae2.i iVar = ((ae2.g) eVar.a(ae2.g.class)).f2613n;
            if (iVar != null) {
                my3 my3Var = my3.LIVE_KTV_SING_STATE_END;
                List list = ((ae2.g) eVar.a(ae2.g.class)).f2617r;
                iVar.i(my3Var, list != null ? (sq1) n0.Y(list, 1) : null);
            }
            ae2.i iVar2 = ((ae2.g) eVar.a(ae2.g.class)).f2613n;
            if (iVar2 != null) {
                o2 o2Var = (o2) this.f353804h;
                o2Var.getClass();
                sq1 songInfo = iVar2.f2627a;
                kotlin.jvm.internal.o.g(songInfo, "songInfo");
                o2Var.q4();
            }
        }
    }

    @Override // q82.b
    public void f1(String songUniqueId, int i16) {
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        m2.j("KTVSongPlayManager", "onPlayBGMEnd , songUniqueId: " + songUniqueId + " errorCode: " + i16 + " cur: " + i() + " role: " + this.f353810q, null);
        if (k() && j(songUniqueId)) {
            LiveRoomControllerStore liveRoomControllerStore = this.f353800d;
            kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
            d72.y.f208552a.i(liveRoomControllerStore, new q82.d(liveRoomControllerStore, songUniqueId, i16));
        }
    }

    @Override // y82.a
    public void g(String songUniqueId, y82.d errorParams) {
        v82.b bVar;
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        kotlin.jvm.internal.o.g(errorParams, "errorParams");
        m2.j("KTVSongPlayManager", "notifySingError songUniqueId: ".concat(songUniqueId), null);
        if (j(songUniqueId)) {
            boolean zK = k();
            n92.a aVar = this.f353804h;
            tb2.e eVar = this.f353801e;
            if (!zK) {
                h("notifySingError");
                List list = (List) ((g3) ((ae2.g) eVar.a(ae2.g.class)).A).getValue();
                if (list != null) {
                    kotlin.jvm.internal.o.e(aVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.ktv.controller.FinderLiveKTVSingController");
                    ((o2) aVar).j4(list, false);
                    return;
                }
                return;
            }
            ae2.i iVar = ((ae2.g) eVar.a(ae2.g.class)).f2613n;
            if (iVar != null) {
                n92.a.K1(aVar, iVar.f2627a, null, 2, null);
            }
            h("notifySingError");
            ah0.v.V(c.f353774d);
            int iOrdinal = errorParams.f432856a.ordinal();
            if (iOrdinal == 0) {
                bVar = v82.b.f380210o;
            } else {
                if (iOrdinal != 1) {
                    throw new oh5.j();
                }
                bVar = v82.b.f380209n;
            }
            ((v82.f) eVar.a(v82.f.class)).B3(songUniqueId, bVar, new d(errorParams));
        }
    }

    public final void h(String str) {
        m2.j("KTVSongPlayManager", "clearStates, source: " + str, null);
        m2.j("KTVSongPlayManager", "destroyCurSingEngine, source: " + str, null);
        p82.b bVar = this.f353805i;
        if (bVar != null) {
            z zVar = (z) bVar;
            m2.j(zVar.f353821d, "stop", null);
            y82.c cVar = zVar.f353823f;
            if (cVar != null) {
                cVar.c(null);
            }
            y82.c cVar2 = zVar.f353823f;
            if (cVar2 != null) {
                cVar2.V0();
            }
            zVar.f353828k.destroy();
            q2 q2Var = zVar.f353826i;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
        }
        this.f353805i = null;
        this.f353810q = null;
        m2.j("KTVSongPlayManager", "currChorusRole: null", null);
    }

    public final String i() {
        pz3 pz3Var;
        ae2.i iVar = ((ae2.g) this.f353801e.a(ae2.g.class)).f2613n;
        if (iVar == null || (pz3Var = iVar.f2629c) == null) {
            return null;
        }
        return pz3Var.f407818e;
    }

    public final boolean j(String str) {
        return kotlin.jvm.internal.o.b(i(), str);
    }

    public final boolean k() {
        TXChorusMusicPlayer.TXChorusRole tXChorusRole = this.f353810q;
        return tXChorusRole == null || tXChorusRole == TXChorusMusicPlayer.TXChorusRole.TXChorusRoleLeadSinger;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l() {
        /*
            r5 = this;
            p82.b r0 = r5.f353805i
            if (r0 == 0) goto Le
            s82.z r0 = (s82.z) r0
            boolean r0 = r0.b()
            r1 = 1
            if (r0 != r1) goto Le
            goto Lf
        Le:
            r1 = 0
        Lf:
            if (r1 == 0) goto L55
            p82.b r0 = r5.f353805i
            if (r0 == 0) goto L55
            s82.z r0 = (s82.z) r0
            long r1 = java.lang.System.currentTimeMillis()
            long r3 = r0.f353824g
            long r1 = r1 - r3
            long r3 = r0.f353825h
            long r1 = r1 + r3
            p82.c r3 = r0.f353822e
            if (r3 == 0) goto L55
            ae2.q r0 = r0.f353820c
            if (r0 == 0) goto L2e
            java.lang.String r0 = r0.a()
            goto L30
        L2e:
            java.lang.String r0 = ""
        L30:
            float r1 = (float) r1
            s82.v r3 = (s82.v) r3
            boolean r0 = r3.j(r0)
            if (r0 != 0) goto L3a
            goto L55
        L3a:
            tb2.e r0 = r3.f353801e
            java.lang.Class<ae2.g> r2 = ae2.g.class
            androidx.lifecycle.c1 r0 = r0.a(r2)
            ae2.g r0 = (ae2.g) r0
            ae2.i r0 = r0.f2613n
            if (r0 == 0) goto L55
            int r1 = (int) r1
            wq4.oz3 r2 = r0.f2630d
            monitor-enter(r2)
            wq4.oz3 r0 = r0.f2630d     // Catch: java.lang.Throwable -> L52
            r0.f406915d = r1     // Catch: java.lang.Throwable -> L52
            monitor-exit(r2)
            goto L55
        L52:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s82.v.l():void");
    }

    public void m(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame) {
        if (k() && tRTCAudioFrame != null) {
            p82.b bVar = this.f353805i;
            if (bVar != null && ((z) bVar).b()) {
                p82.b bVar2 = this.f353805i;
                if (bVar2 != null) {
                    z zVar = (z) bVar2;
                    TXChorusMusicPlayer.TXChorusRole tXChorusRole = zVar.f353819b;
                    if ((tXChorusRole == null || tXChorusRole == TXChorusMusicPlayer.TXChorusRole.TXChorusRoleLeadSinger) && zVar.b()) {
                        long jCurrentTimeMillis = (System.currentTimeMillis() - zVar.f353824g) + zVar.f353825h;
                        m2.j(zVar.f353821d, "onScoreProcess offsetTime: " + jCurrentTimeMillis + " localBGMProgress: " + zVar.f353827j, null);
                        ae2.q qVar = zVar.f353820c;
                        if ((qVar == null || qVar.f2678b.f2668c) ? false : true) {
                            p82.c cVar = zVar.f353822e;
                            if (cVar != null) {
                                ((v) cVar).e(qVar != null ? qVar.a() : "", 0, false, jCurrentTimeMillis);
                            }
                        } else {
                            y82.c cVar2 = zVar.f353823f;
                            if (cVar2 != null) {
                                cVar2.e(tRTCAudioFrame, jCurrentTimeMillis, ((u) zVar.f353818a).c());
                            }
                        }
                    }
                }
                if (this.f353806m.c()) {
                    return;
                }
                this.f353811r.c(tRTCAudioFrame);
            }
        }
    }

    public void n(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame) {
        if (tRTCAudioFrame != null) {
            long j16 = tRTCAudioFrame.timestamp;
            if (j16 - this.f353808o > (j4.f304079a.E() ? 1000L : 2000L)) {
                long networkTimestamp = TXLiveBase.getNetworkTimestamp();
                kx3 kx3Var = new kx3();
                sh0.v vVar = sh0.v.f356151e;
                kx3Var.f403539d = 256;
                b04 b04Var = new b04();
                b04Var.f395203d = networkTimestamp;
                long j17 = this.f353809p;
                this.f353809p = 1 + j17;
                b04Var.f395204e = j17;
                kx3Var.f403540e = b04Var;
                tRTCAudioFrame.extraData = kx3Var.toByteArray();
                this.f353808o = j16;
                if (this.f353809p >= Database.DictDefaultMatchValue) {
                    this.f353809p = 0L;
                }
            }
        }
    }

    public void o(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame, String str) {
        byte[] bArr;
        b04 b04Var;
        if (tRTCAudioFrame == null || (bArr = tRTCAudioFrame.extraData) == null) {
            return;
        }
        try {
            kx3 kx3Var = new kx3();
            try {
                kx3Var.parseFrom(bArr);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
            int i16 = (int) kx3Var.f403539d;
            sh0.v vVar = sh0.v.f356151e;
            if (!ah0.v.y(i16, 256) || (b04Var = kx3Var.f403540e) == null) {
                return;
            }
            long j16 = b04Var.f395203d;
            if (j16 > 0) {
                long networkTimestamp = TXLiveBase.getNetworkTimestamp();
                if (networkTimestamp >= j16) {
                    long j17 = networkTimestamp - j16;
                    if (str != null) {
                        ((v82.f) this.f353801e.a(v82.f.class)).A3(str, j17);
                    }
                }
            }
        } catch (Exception e17) {
            m2.e("KTVSongPlayManager", "handleSeiMessage onRemoteUserAudioFrame Exception:" + e17.getMessage(), null);
        }
    }

    public final void p(int i16) {
        TXAudioEffectManager audioEffectManager;
        StringBuilder sb6 = new StringBuilder("setVoiceCaptureVolume isMute: ");
        u uVar = this.f353806m;
        sb6.append(uVar.c());
        m2.j("KTVSongPlayManager", sb6.toString(), null);
        if (uVar.c() || (audioEffectManager = this.f353802f.getAudioEffectManager()) == null) {
            return;
        }
        audioEffectManager.setVoiceCaptureVolume(i16);
    }

    public final void q(int i16) {
        m2.j("KTVSongPlayManager", "setVoiceEarCaptureVolume value: " + i16 + " mute: " + this.f353806m.c(), null);
        this.f353802f.getAudioEffectManager().setVoiceEarMonitorVolume((int) (((float) i16) * 0.8f));
    }

    @Override // q82.b
    public void v0(String songUniqueId) {
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        m2.j("KTVSongPlayManager", "onPlayBGMPause, songUniqueId: " + songUniqueId + " cur: " + i() + " role: " + this.f353810q, null);
        if (k() && j(songUniqueId)) {
            ae2.i iVar = ((ae2.g) this.f353801e.a(ae2.g.class)).f2613n;
            if (iVar != null) {
                iVar.d();
            }
            LiveRoomControllerStore liveRoomControllerStore = this.f353800d;
            kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
            d72.y.f208552a.i(liveRoomControllerStore, new q82.e(liveRoomControllerStore, songUniqueId));
        }
    }

    @Override // q82.b
    public void w1(String songUniqueId) {
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        m2.j("KTVSongPlayManager", "onPlayBGMStop, songUniqueId: " + songUniqueId + " cur: " + i() + " role: " + this.f353810q, null);
        if (k() && j(songUniqueId)) {
            LiveRoomControllerStore liveRoomControllerStore = this.f353800d;
            kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
            d72.y.f208552a.i(liveRoomControllerStore, new q82.h(liveRoomControllerStore, songUniqueId));
        }
    }
}
