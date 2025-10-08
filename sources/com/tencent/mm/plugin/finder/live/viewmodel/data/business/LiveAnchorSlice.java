package com.tencent.mm.plugin.finder.live.viewmodel.data.business;

import ah0.v;
import android.content.res.Resources;
import bv4.n0;
import ci0.a;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FinderLivePauseActionEvent;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.sb;
import java.util.List;
import kotlin.jvm.internal.o;
import o32.g;
import oh5.n;
import qb2.dd;
import qb2.e4;
import qb2.hc;
import qb2.nc;
import th0.q;
import vh0.p;
import x52.nl;
import zd2.d4;
import zd2.e;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class LiveAnchorSlice extends e {

    /* renamed from: f, reason: collision with root package name */
    public final String f110592f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f110593g;

    /* renamed from: h, reason: collision with root package name */
    public int f110594h;

    /* renamed from: i, reason: collision with root package name */
    public long f110595i;

    /* renamed from: m, reason: collision with root package name */
    public final IListener f110596m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAnchorSlice(tb2.e liveContext) {
        super(liveContext);
        o.g(liveContext, "liveContext");
        this.f110592f = "LiveAnchorSlice";
        final b0 b0Var = b0.f50648d;
        this.f110596m = new IListener<FinderLivePauseActionEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.viewmodel.data.business.LiveAnchorSlice$notifyPausePushingLive$1
            {
                this.__eventId = 1760235184;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws Resources.NotFoundException {
                LiveAnchorSlice$notifyPausePushingLive$1 liveAnchorSlice$notifyPausePushingLive$1;
                boolean z16;
                q qVar;
                p pVar;
                FinderLivePauseActionEvent event = (FinderLivePauseActionEvent) iEvent;
                o.g(event, "event");
                if (q.Q1 != null) {
                    z16 = true;
                    liveAnchorSlice$notifyPausePushingLive$1 = this;
                } else {
                    liveAnchorSlice$notifyPausePushingLive$1 = this;
                    z16 = false;
                }
                LiveAnchorSlice liveAnchorSlice = liveAnchorSlice$notifyPausePushingLive$1.f110597d;
                boolean zQ4 = ((v0) ((x0) liveAnchorSlice.business(x0.class)).business(v0.class)).Q4();
                boolean z17 = ((x0) liveAnchorSlice.business(x0.class)).f444317q.getLong(0) != 0;
                boolean zY = v.y(((v0) liveAnchorSlice.business(v0.class)).W1, 524288);
                boolean zY3 = ((v0) liveAnchorSlice.business(v0.class)).Y3();
                List list = ((d4) liveAnchorSlice.business(d4.class)).f443714w;
                boolean z18 = (list != null ? list.size() : 0) > 0;
                int iIntValue = ((Number) ((g) ((n) nl.B4).getValue()).p()).intValue();
                q qVar2 = q.Q1;
                if (qVar2 != null) {
                    if (qVar2 == null) {
                        q.Q1 = new q(a.f23895a.a());
                    }
                    qVar = q.Q1;
                    o.d(qVar);
                } else {
                    qVar = null;
                }
                boolean zF = (qVar == null || (pVar = qVar.D) == null) ? false : pVar.f();
                StringBuilder sb6 = new StringBuilder("[notifyPausePushingLive] isAnchor = ");
                sb6.append(z16);
                sb6.append(", isLiveStarted = ");
                sb6.append(z17);
                sb6.append(", isLiveFinish = ");
                sb6.append(zQ4);
                sb6.append(", isLivePaused = ");
                sb6.append(zY);
                sb6.append(", isAudioMode = ");
                sb6.append(zY3);
                sb6.append(", pause = ");
                sb sbVar = event.f51634g;
                sb6.append(sbVar.f214082a);
                sb6.append(", isAnchorLinkMic = ");
                sb6.append(z18);
                sb6.append(", pauseWay = ");
                sb6.append(iIntValue);
                sb6.append(", isFloatMode = ");
                sb6.append(zF);
                String string = sb6.toString();
                String str = liveAnchorSlice.f110592f;
                m2.j(str, string, null);
                if (!z16 || zQ4) {
                    m2.j(str, "is not Anchor, isLiveFinish, return ", null);
                } else if (zY3) {
                    m2.j(str, "isAudioMode, return ", null);
                } else {
                    if (z17 && !zQ4 && !zF) {
                        m2.j(str, "isFloatMode = " + zF, null);
                        event.f51635h.f214150a = true;
                        return true;
                    }
                    if (iIntValue == 0) {
                        if (sbVar.f214082a) {
                            if (qVar != null) {
                                qVar.C0();
                            }
                        } else if (qVar != null) {
                            qVar.Y0(null, null);
                        }
                    } else if (sbVar.f214082a) {
                        if (z17) {
                            if (!zY) {
                                ((v4) ((s00.x0) n0.c(s00.x0.class))).getClass();
                                nc.f334681a.I(0);
                                if (qVar != null) {
                                    qVar.h0();
                                }
                                liveAnchorSlice.f110593g = true;
                                return true;
                            }
                        } else if (qVar != null) {
                            qVar.C0();
                        }
                    } else if (z17) {
                        if (liveAnchorSlice.f110593g) {
                            ((v4) ((s00.x0) n0.c(s00.x0.class))).getClass();
                            dd ddVar = nc.f334713y;
                            if (ddVar != null) {
                                ((e4) ddVar).Y(2, 0, new hc());
                            }
                            if (qVar != null) {
                                qVar.Y0(null, null);
                            }
                            if (qVar != null) {
                                qVar.o0();
                            }
                        }
                    } else if (qVar != null) {
                        qVar.Y0(null, null);
                    }
                }
                return true;
            }
        };
    }

    public final long A3() {
        return this.f110595i;
    }

    public final int B3() {
        return this.f110594h;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        this.f110596m.dead();
        this.f110593g = false;
    }
}
