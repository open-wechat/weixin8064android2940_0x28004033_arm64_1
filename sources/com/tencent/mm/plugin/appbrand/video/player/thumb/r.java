package com.tencent.mm.plugin.appbrand.video.player.thumb;

import com.tencent.mm.hardcoder.HardCoderJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.TPPlayerMsg;
import com.tencent.thumbplayer.tplayer.TPPlayer;
import java.util.Objects;
import tk4.b0;

/* loaded from: classes14.dex */
public final class r implements j63.k, j63.d, j63.n, j63.i, j63.m, j63.e, j63.g, j63.h, j63.j, j63.l {

    /* renamed from: d */
    public final /* synthetic */ u f85647d;

    public r(u uVar) {
        this.f85647d = uVar;
    }

    @Override // j63.d
    public void a(j63.o mp5) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        m2.j(this.f85647d.B(), "onBufferingEnd", null);
    }

    @Override // j63.d
    public void b(j63.o mp5) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        m2.j(this.f85647d.B(), "onBufferingStart", null);
    }

    @Override // j63.i
    public void c(j63.o mp5, int i16, long j16, long j17, Object obj) {
        int iB;
        int i17;
        u uVar;
        m71.l lVar;
        kotlin.jvm.internal.o.g(mp5, "mp");
        this.f85647d.B();
        Objects.toString(obj);
        if (201 == i16 && 7 == this.f85647d.getState()) {
            m2.j(this.f85647d.B(), "onInfo, buffering end when COMPLETE, notify seek complete", null);
            u uVar2 = this.f85647d;
            uVar2.f85652c = false;
            m71.n nVar = uVar2.f85661l;
            if (nVar != null) {
                nVar.a(uVar2);
            }
        }
        int i18 = 3;
        if (i16 == 106) {
            iB = 0;
            i17 = i18;
        } else {
            if (i16 != 200) {
                if (i16 == 201) {
                    u uVar3 = this.f85647d;
                    if (uVar3.f85653d) {
                        uVar3.f85653d = false;
                        j63.r rVar = uVar3.f85650a;
                        if (rVar == null) {
                            kotlin.jvm.internal.o.o("player");
                            throw null;
                        }
                        Object objM = rVar.m();
                        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type com.tencent.thumbplayer.tplayer.TPPlayer");
                        iB = l.b((TPPlayer) objM);
                        i17 = 702;
                    }
                }
                i18 = -1;
            } else {
                if (!(3 == this.f85647d.getState()) && !this.f85647d.f85652c) {
                    j63.r rVar2 = this.f85647d.f85650a;
                    if (rVar2 == null) {
                        kotlin.jvm.internal.o.o("player");
                        throw null;
                    }
                    Object objM2 = rVar2.m();
                    kotlin.jvm.internal.o.e(objM2, "null cannot be cast to non-null type com.tencent.thumbplayer.tplayer.TPPlayer");
                    iB = l.b((TPPlayer) objM2);
                    this.f85647d.f85653d = true;
                    i17 = 701;
                }
                i18 = -1;
            }
            iB = 0;
            i17 = i18;
        }
        if (-1 != i17 && (lVar = (uVar = this.f85647d).f85657h) != null) {
            lVar.a(uVar, i17, iB);
        }
        if (1006 == i16) {
            if (obj instanceof TPPlayerMsg.TPDownLoadProgressInfo) {
                u uVar4 = this.f85647d;
                j63.r rVar3 = uVar4.f85650a;
                if (rVar3 == null) {
                    kotlin.jvm.internal.o.o("player");
                    throw null;
                }
                Object objM3 = rVar3.m();
                kotlin.jvm.internal.o.e(objM3, "null cannot be cast to non-null type com.tencent.thumbplayer.tplayer.TPPlayer");
                int iB2 = l.b((TPPlayer) objM3);
                uVar4.B();
                Integer num = uVar4.f85654e;
                if (num == null || iB2 != num.intValue()) {
                    m71.f fVar = uVar4.f85662m;
                    if (fVar != null) {
                        fVar.a(uVar4, iB2);
                    }
                    uVar4.f85654e = Integer.valueOf(iB2);
                }
            } else {
                m2.s(this.f85647d.B(), "onInfo, extraObject is not TPDownLoadProgressInfo", null);
            }
        }
        u uVar5 = this.f85647d;
        j63.r rVar4 = uVar5.f85650a;
        if (rVar4 == null) {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
        Object objM4 = rVar4.m();
        kotlin.jvm.internal.o.e(objM4, "null cannot be cast to non-null type com.tencent.thumbplayer.tplayer.TPPlayer");
        uVar5.B();
        Objects.toString(obj);
        try {
            if (i16 == 252) {
                m2.j(uVar5.B(), "TP_PLAYER_INFO_LONG1_ADAPTIVE_SWITCH_DEF_END\uff1aarg1: " + j16 + ", arg2: " + j17 + ", extraObject: " + obj, null);
                m71.i iVar = uVar5.f85664o;
                if (iVar != null) {
                    ((b0) iVar).a(String.valueOf(j16));
                }
            } else {
                if (i16 != 1006) {
                    return;
                }
                m2.j(uVar5.B(), "TP_PLAYER_INFO_OBJECT_DOWNLOAD_PROGRESS_UPDATE\uff1aarg1: " + j16 + ", arg2: " + j17 + ", extraObject: " + obj, null);
            }
        } catch (Exception e16) {
            m2.n(uVar5.B(), e16, "", new Object[0]);
        }
    }

    @Override // j63.j
    public void d(j63.o mp5, long j16, long j17) {
        kotlin.jvm.internal.o.g(mp5, "mp");
    }

    @Override // j63.h
    public void e(j63.o mp5) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        m2.j(this.f85647d.B(), "onFirstFrameRenderStart", null);
    }

    @Override // j63.n
    public void f(j63.o mp5, int i16, int i17) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        u uVar = this.f85647d;
        m71.q qVar = uVar.f85663n;
        if (qVar != null) {
            qVar.a(uVar, i16, i17);
        }
    }

    @Override // j63.m
    public void g(j63.o mp5, int i16, int i17) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        m2.j(this.f85647d.B(), "onStateChange from " + i16 + " to " + i17, null);
    }

    @Override // j63.k
    public void h(j63.o mp5, j63.s mediaInfo) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        u uVar = this.f85647d;
        m71.m mVar = uVar.f85659j;
        if (mVar != null) {
            mVar.a(uVar);
        }
    }

    @Override // j63.e
    public void i(j63.o mp5) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        u uVar = this.f85647d;
        m71.g gVar = uVar.f85660k;
        if (gVar != null) {
            gVar.a(uVar);
        }
    }

    @Override // j63.g
    public void j(j63.o mp5, int i16, int i17) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        u uVar = this.f85647d;
        m2.s(uVar.B(), "onError, errorType: " + i16 + ", errorCode: " + i17 + ", errorType: " + i16 + ", errorCode: " + i17, null);
        if (1000 == i17) {
            return;
        }
        if (1100 == i16) {
            if (11070000 <= i17 && i17 < 11080000) {
                int i18 = i17 - 11070000;
                m71.j jVar = uVar.f85658i;
                if (jVar != null) {
                    jVar.a(uVar, HardCoderJNI.CLIENT_CONNECT, i18);
                    return;
                }
                return;
            }
        }
        int i19 = (-10000) - i16;
        m71.j jVar2 = uVar.f85658i;
        if (jVar2 != null) {
            jVar2.a(uVar, i19, i17);
        }
    }

    @Override // j63.l
    public void k(j63.o mp5) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        u uVar = this.f85647d;
        uVar.f85652c = false;
        m71.n nVar = uVar.f85661l;
        if (nVar != null) {
            nVar.a(uVar);
        }
    }
}
