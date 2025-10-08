package com.tencent.mm.plugin.sns.statistics;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.autogen.events.SnsTimelineRespListNotifyEvent;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;
import pw3.x0;

/* loaded from: classes4.dex */
public class o {
    public int A;
    public long A0;
    public int B;
    public long B0;
    public int C;
    public long C0;
    public int D;
    public final HashSet D0;
    public int E;
    public final HashSet E0;
    public int F;
    public final HashSet F0;
    public int G;
    public final HashSet G0;
    public int H;
    public final HashSet H0;
    public int I;
    public final HashSet I0;

    /* renamed from: J, reason: collision with root package name */
    public int f155158J;
    public final HashSet J0;
    public int K;
    public final HashSet K0;
    public int L;
    public final HashSet L0;
    public long M;
    public final HashSet M0;
    public long N;
    public final HashSet N0;
    public long O;
    public final HashSet O0;
    public long P;
    public final HashSet P0;
    public long Q;
    public final HashSet Q0;
    public long R;
    public final HashSet R0;
    public long S;
    public final HashSet S0;
    public long T;
    public int T0;
    public long U;
    public int U0;
    public long V;
    public final HashSet V0;
    public long W;
    public final HashSet W0;
    public long X;
    public final HashSet X0;
    public long Y;
    public final HashSet Y0;
    public long Z;
    public final HashSet Z0;

    /* renamed from: a, reason: collision with root package name */
    public long f155159a;

    /* renamed from: a0, reason: collision with root package name */
    public long f155160a0;

    /* renamed from: a1, reason: collision with root package name */
    public final HashSet f155161a1;

    /* renamed from: b, reason: collision with root package name */
    public long f155162b;

    /* renamed from: b0, reason: collision with root package name */
    public long f155163b0;

    /* renamed from: b1, reason: collision with root package name */
    public final HashSet f155164b1;

    /* renamed from: c, reason: collision with root package name */
    public int f155165c;

    /* renamed from: c0, reason: collision with root package name */
    public long f155166c0;

    /* renamed from: c1, reason: collision with root package name */
    public final HashSet f155167c1;

    /* renamed from: d, reason: collision with root package name */
    public int f155168d;

    /* renamed from: d0, reason: collision with root package name */
    public long f155169d0;

    /* renamed from: d1, reason: collision with root package name */
    public final HashSet f155170d1;

    /* renamed from: e, reason: collision with root package name */
    public int f155171e;

    /* renamed from: e0, reason: collision with root package name */
    public long f155172e0;

    /* renamed from: e1, reason: collision with root package name */
    public final HashSet f155173e1;

    /* renamed from: f, reason: collision with root package name */
    public int f155174f;

    /* renamed from: f0, reason: collision with root package name */
    public long f155175f0;

    /* renamed from: f1, reason: collision with root package name */
    public final HashSet f155176f1;

    /* renamed from: g, reason: collision with root package name */
    public int f155177g;

    /* renamed from: g0, reason: collision with root package name */
    public long f155178g0;

    /* renamed from: g1, reason: collision with root package name */
    public final HashSet f155179g1;

    /* renamed from: h, reason: collision with root package name */
    public int f155180h;

    /* renamed from: h0, reason: collision with root package name */
    public long f155181h0;

    /* renamed from: h1, reason: collision with root package name */
    public final HashSet f155182h1;

    /* renamed from: i, reason: collision with root package name */
    public int f155183i;

    /* renamed from: i0, reason: collision with root package name */
    public long f155184i0;

    /* renamed from: i1, reason: collision with root package name */
    public final HashSet f155185i1;

    /* renamed from: j, reason: collision with root package name */
    public int f155186j;

    /* renamed from: j0, reason: collision with root package name */
    public long f155187j0;

    /* renamed from: j1, reason: collision with root package name */
    public final IListener f155188j1;

    /* renamed from: k, reason: collision with root package name */
    public int f155189k;

    /* renamed from: k0, reason: collision with root package name */
    public long f155190k0;

    /* renamed from: k1, reason: collision with root package name */
    public long f155191k1;

    /* renamed from: l, reason: collision with root package name */
    public int f155192l;

    /* renamed from: l0, reason: collision with root package name */
    public long f155193l0;

    /* renamed from: m, reason: collision with root package name */
    public String f155194m;

    /* renamed from: m0, reason: collision with root package name */
    public long f155195m0;

    /* renamed from: n, reason: collision with root package name */
    public String f155196n;

    /* renamed from: n0, reason: collision with root package name */
    public long f155197n0;

    /* renamed from: o, reason: collision with root package name */
    public String f155198o;

    /* renamed from: o0, reason: collision with root package name */
    public long f155199o0;

    /* renamed from: p, reason: collision with root package name */
    public int f155200p;

    /* renamed from: p0, reason: collision with root package name */
    public long f155201p0;

    /* renamed from: q, reason: collision with root package name */
    public int f155202q;

    /* renamed from: q0, reason: collision with root package name */
    public long f155203q0;

    /* renamed from: r, reason: collision with root package name */
    public int f155204r;

    /* renamed from: r0, reason: collision with root package name */
    public long f155205r0;

    /* renamed from: s, reason: collision with root package name */
    public int f155206s;

    /* renamed from: s0, reason: collision with root package name */
    public int f155207s0;

    /* renamed from: t, reason: collision with root package name */
    public int f155208t;

    /* renamed from: t0, reason: collision with root package name */
    public String f155209t0;

    /* renamed from: u, reason: collision with root package name */
    public int f155210u;

    /* renamed from: u0, reason: collision with root package name */
    public int f155211u0;

    /* renamed from: v, reason: collision with root package name */
    public int f155212v;

    /* renamed from: v0, reason: collision with root package name */
    public final String f155213v0;

    /* renamed from: w, reason: collision with root package name */
    public int f155214w;

    /* renamed from: w0, reason: collision with root package name */
    public long f155215w0;

    /* renamed from: x, reason: collision with root package name */
    public int f155216x;

    /* renamed from: x0, reason: collision with root package name */
    public long f155217x0;

    /* renamed from: y, reason: collision with root package name */
    public int f155218y;

    /* renamed from: y0, reason: collision with root package name */
    public long f155219y0;

    /* renamed from: z, reason: collision with root package name */
    public int f155220z;

    /* renamed from: z0, reason: collision with root package name */
    public long f155221z0;

    public o() {
        this.f155159a = -1L;
        this.f155162b = 0L;
        this.f155165c = 0;
        this.f155168d = 0;
        this.f155171e = 0;
        this.f155174f = 0;
        this.f155177g = 0;
        this.f155180h = 0;
        this.f155183i = 0;
        this.f155186j = 0;
        this.f155189k = 0;
        this.f155192l = 0;
        this.f155194m = "";
        this.f155196n = "";
        this.f155198o = "";
        this.f155202q = 0;
        this.f155204r = 0;
        this.f155206s = 0;
        this.f155208t = 0;
        this.f155210u = 0;
        this.f155212v = 0;
        this.f155214w = 0;
        this.f155216x = 0;
        this.f155218y = 0;
        this.f155220z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.H = 0;
        this.I = 0;
        this.f155158J = 0;
        this.K = 0;
        this.L = 0;
        this.M = 0L;
        this.N = 0L;
        this.O = 0L;
        this.P = 0L;
        this.Q = 0L;
        this.R = 0L;
        this.S = 0L;
        this.T = 0L;
        this.U = 0L;
        this.V = 0L;
        this.W = 0L;
        this.X = 0L;
        this.Y = 0L;
        this.Z = 0L;
        this.f155160a0 = 0L;
        this.f155163b0 = 0L;
        this.f155166c0 = 0L;
        this.f155169d0 = 0L;
        this.f155172e0 = 0L;
        this.f155175f0 = 0L;
        this.f155178g0 = 0L;
        this.f155181h0 = 0L;
        this.f155184i0 = 0L;
        this.f155187j0 = 0L;
        this.f155190k0 = 0L;
        this.f155193l0 = 0L;
        this.f155195m0 = 0L;
        this.f155197n0 = 0L;
        this.f155199o0 = 0L;
        this.f155201p0 = 0L;
        this.f155203q0 = 0L;
        this.f155205r0 = 0L;
        this.f155215w0 = 0L;
        this.f155217x0 = 0L;
        this.f155219y0 = 0L;
        this.f155221z0 = 0L;
        this.A0 = 0L;
        this.B0 = 0L;
        this.C0 = 0L;
        this.D0 = new HashSet();
        this.E0 = new HashSet();
        this.F0 = new HashSet();
        this.G0 = new HashSet();
        this.H0 = new HashSet();
        this.I0 = new HashSet();
        this.J0 = new HashSet();
        this.K0 = new HashSet();
        this.L0 = new HashSet();
        this.M0 = new HashSet();
        this.N0 = new HashSet();
        this.O0 = new HashSet();
        this.P0 = new HashSet();
        this.Q0 = new HashSet();
        this.R0 = new HashSet();
        this.S0 = new HashSet();
        this.T0 = Integer.MAX_VALUE;
        this.U0 = 0;
        this.V0 = new HashSet();
        this.W0 = new HashSet();
        this.X0 = new HashSet();
        this.Y0 = new HashSet();
        this.Z0 = new HashSet();
        this.f155161a1 = new HashSet();
        this.f155164b1 = new HashSet();
        this.f155167c1 = new HashSet();
        this.f155170d1 = new HashSet();
        this.f155173e1 = new HashSet();
        this.f155176f1 = new HashSet();
        this.f155179g1 = new HashSet();
        this.f155182h1 = new HashSet();
        this.f155185i1 = new HashSet();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<SnsTimelineRespListNotifyEvent> iListener = new IListener<SnsTimelineRespListNotifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper$1
            {
                this.__eventId = 770619130;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper$1");
                SnsTimelineRespListNotifyEvent snsTimelineRespListNotifyEvent = (SnsTimelineRespListNotifyEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper$1");
                if (snsTimelineRespListNotifyEvent instanceof SnsTimelineRespListNotifyEvent) {
                    StringBuilder sb6 = new StringBuilder("IListener callback ");
                    o oVar = this.f155072d;
                    sb6.append(o.a(oVar));
                    m2.j("MicroMsg.SnsBrowseInfoHelper", sb6.toString(), null);
                    if (o.a(oVar) != -1 && o.a(oVar) < 0) {
                        Iterator it = snsTimelineRespListNotifyEvent.f52184g.f214685a.iterator();
                        while (it.hasNext()) {
                            if (((Long) it.next()).longValue() > o.a(oVar)) {
                                SnsMethodCalculate.markStartTimeMs("access$108", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                                oVar.f155186j++;
                                SnsMethodCalculate.markEndTimeMs("access$108", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                            }
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper$1");
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper$1");
                return false;
            }
        };
        this.f155188j1 = iListener;
        this.f155191k1 = 0L;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        iListener.alive();
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public static /* synthetic */ long a(o oVar) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        long j16 = oVar.f155159a;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        return j16;
    }

    public void A(long j16) {
        SnsMethodCalculate.markStartTimeMs("setListFirstId", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        this.f155159a = j16;
        SnsMethodCalculate.markEndTimeMs("setListFirstId", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(com.tencent.mm.plugin.sns.storage.SnsInfo r22, com.tencent.mm.protocal.protobuf.TimeLineObject r23, int r24) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.statistics.o.b(com.tencent.mm.plugin.sns.storage.SnsInfo, com.tencent.mm.protocal.protobuf.TimeLineObject, int):void");
    }

    public void c(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("handleBrowseAdCanvasTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        if (z16) {
            this.f155217x0 = System.currentTimeMillis();
        } else if (this.f155217x0 > 0) {
            this.f155215w0 += System.currentTimeMillis() - this.f155217x0;
            this.f155217x0 = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("handleBrowseAdCanvasTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public void d(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("handleBrowseExternalArticleTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        if (z16) {
            this.f155187j0 = System.currentTimeMillis();
        } else if (this.f155187j0 > 0) {
            this.f155184i0 += System.currentTimeMillis() - this.f155187j0;
            this.f155187j0 = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("handleBrowseExternalArticleTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public void e(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("handleBrowseFinderChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        if (z16) {
            this.T = System.currentTimeMillis();
        } else if (this.T > 0) {
            this.S += System.currentTimeMillis() - this.T;
            this.T = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("handleBrowseFinderChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public void f(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("handleBrowseForwardAdLongVideoTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        if (z16) {
            this.f155205r0 = System.currentTimeMillis();
        } else if (this.f155205r0 > 0) {
            this.f155203q0 += System.currentTimeMillis() - this.f155205r0;
            this.f155205r0 = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("handleBrowseForwardAdLongVideoTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public void g(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("handleBrowseFullScreenAdImageTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        if (z16) {
            this.f155193l0 = System.currentTimeMillis();
        } else if (this.f155193l0 > 0) {
            this.f155190k0 += System.currentTimeMillis() - this.f155193l0;
            this.f155193l0 = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("handleBrowseFullScreenAdImageTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public void h(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("handleBrowseFullScreenAdLongVideoTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        if (z16) {
            this.f155201p0 = System.currentTimeMillis();
        } else if (this.f155201p0 > 0) {
            this.f155199o0 += System.currentTimeMillis() - this.f155201p0;
            this.f155201p0 = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("handleBrowseFullScreenAdLongVideoTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public void i(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("handleBrowseFullScreenAdSightTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        if (z16) {
            this.f155197n0 = System.currentTimeMillis();
        } else if (this.f155197n0 > 0) {
            this.f155195m0 += System.currentTimeMillis() - this.f155197n0;
            this.f155197n0 = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("handleBrowseFullScreenAdSightTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public void j(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("handleBrowseFullScreenImageTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        if (z16) {
            this.f155169d0 = System.currentTimeMillis();
        } else if (this.f155169d0 > 0) {
            this.f155166c0 += System.currentTimeMillis() - this.f155169d0;
            this.f155169d0 = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("handleBrowseFullScreenImageTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public void k(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("handleBrowseFullScreenSightTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        if (z16) {
            this.f155175f0 = System.currentTimeMillis();
        } else if (this.f155175f0 > 0) {
            this.f155172e0 += System.currentTimeMillis() - this.f155175f0;
            this.f155175f0 = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("handleBrowseFullScreenSightTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public void l(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("handleBrowseMPArticleTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        if (z16) {
            this.f155181h0 = System.currentTimeMillis();
        } else if (this.f155181h0 > 0) {
            this.f155178g0 += System.currentTimeMillis() - this.f155181h0;
            this.f155181h0 = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("handleBrowseMPArticleTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public void m(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("handleBrowseMessageListTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        if (z16) {
            this.Z = System.currentTimeMillis();
        } else if (this.Z > 0) {
            this.Y += System.currentTimeMillis() - this.Z;
            this.Z = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("handleBrowseMessageListTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public void n(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("handleBrowseMusicPlayerChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        if (z16) {
            this.V = System.currentTimeMillis();
        } else if (this.V > 0) {
            this.U += System.currentTimeMillis() - this.V;
            this.V = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("handleBrowseMusicPlayerChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public void o(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("handleBrowseMyAlbumTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        if (z16) {
            this.R = System.currentTimeMillis();
        } else if (this.R > 0) {
            this.Q += System.currentTimeMillis() - this.R;
            this.R = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("handleBrowseMyAlbumTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public void p(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("handleBrowseOtherAlbumTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        if (z16) {
            this.X = System.currentTimeMillis();
        } else if (this.X > 0) {
            this.W += System.currentTimeMillis() - this.X;
            this.X = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("handleBrowseOtherAlbumTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public void q(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("handleBrowseTimelineTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        if (z16) {
            this.P = System.currentTimeMillis();
        } else if (this.P > 0) {
            this.O += System.currentTimeMillis() - this.P;
            this.P = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("handleBrowseTimelineTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public void r(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("handleClickNewPostTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        if (z16) {
            this.f155163b0 = System.currentTimeMillis();
        } else if (this.f155163b0 > 0) {
            this.f155160a0 += System.currentTimeMillis() - this.f155163b0;
            this.f155163b0 = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("handleClickNewPostTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public void s(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("handleForwardBrowseAdCanvasTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        if (z16) {
            this.f155221z0 = System.currentTimeMillis();
        } else if (this.f155221z0 > 0) {
            this.f155219y0 += System.currentTimeMillis() - this.f155221z0;
            this.f155221z0 = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("handleForwardBrowseAdCanvasTimeStatusChanged", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public final String t(HashSet hashSet) {
        SnsMethodCalculate.markStartTimeMs("mergeStringList", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = hashSet.iterator();
        boolean z16 = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (z16) {
                stringBuffer.append(str);
                z16 = false;
            } else {
                stringBuffer.append("|" + str);
            }
        }
        String string = stringBuffer.toString();
        SnsMethodCalculate.markEndTimeMs("mergeStringList", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        return string;
    }

    public void u(SnsInfo snsInfo, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onClickAbum", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("onClickAbum", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
            return;
        }
        if (z16) {
            this.K0.add(x0.V(snsInfo));
        } else {
            this.L0.add(x0.V(snsInfo));
        }
        HashSet hashSet = this.O0;
        hashSet.add(snsInfo.getUserName());
        this.f155174f = hashSet.size();
        if (l4.lb().equals(snsInfo.getUserName())) {
            o(true);
        } else {
            p(true);
        }
        SnsMethodCalculate.markEndTimeMs("onClickAbum", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void v(com.tencent.mm.plugin.sns.storage.SnsInfo r17) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.statistics.o.v(com.tencent.mm.plugin.sns.storage.SnsInfo):void");
    }

    public void w(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("onCommentLikeEvent", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("onCommentLikeEvent", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
            return;
        }
        HashSet hashSet = this.D0;
        hashSet.add(snsInfo.getLocalid());
        this.f155168d = hashSet.size();
        SnsMethodCalculate.markEndTimeMs("onCommentLikeEvent", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public void x(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onFavFeed", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        this.I0.add(str2);
        HashSet hashSet = this.Q0;
        hashSet.add(str);
        hashSet.size();
        SnsMethodCalculate.markEndTimeMs("onFavFeed", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public void y() {
        SnsMethodCalculate.markStartTimeMs("onTimelineCreate", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        m2.j("MicroMsg.SnsBrowseInfoHelper", "onTimelineCreate", null);
        this.f155191k1 = System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("onTimelineCreate", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public void z(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setHasNewSnsMsgWhenEntrance", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
        this.f155189k = z16 ? 1 : 0;
        SnsMethodCalculate.markEndTimeMs("setHasNewSnsMsgWhenEntrance", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
    }

    public o(int i16, String str, int i17, String str2) {
        this();
        this.f155207s0 = i16;
        this.f155209t0 = str;
        this.f155211u0 = i17;
        this.f155213v0 = str2;
    }
}
