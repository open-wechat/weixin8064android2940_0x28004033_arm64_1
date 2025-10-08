package oe2;

import com.tencent.mm.plugin.finder.video.FinderVideoView;
import com.tencent.mm.sdk.platformtools.x8;
import xm2.oa;

/* loaded from: classes4.dex */
public final class e4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g4 f318925d;

    /* renamed from: e */
    public final /* synthetic */ String f318926e;

    /* renamed from: f */
    public final /* synthetic */ long f318927f;

    /* renamed from: g */
    public final /* synthetic */ long f318928g;

    /* renamed from: h */
    public final /* synthetic */ kotlin.jvm.internal.c0 f318929h;

    /* renamed from: i */
    public final /* synthetic */ boolean f318930i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(g4 g4Var, String str, long j16, long j17, kotlin.jvm.internal.c0 c0Var, boolean z16) {
        super(0);
        this.f318925d = g4Var;
        this.f318926e = str;
        this.f318927f = j16;
        this.f318928g = j17;
        this.f318929h = c0Var;
        this.f318930i = z16;
    }

    @Override // di5.a
    public Object invoke() {
        g4 g4Var = this.f318925d;
        if (g4Var.f318952g.get()) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.VideoDownloader", "has stop!", null);
        } else {
            ah0.c cVar = new ah0.c("onMoovReady");
            aw0.f0 f0Var = g4Var.f318950e;
            boolean z16 = f0Var instanceof FinderVideoView;
            long j16 = this.f318927f;
            if (z16) {
                FinderVideoView finderVideoView = (FinderVideoView) f0Var;
                boolean z17 = this.f318929h.f292771d;
                com.tencent.mm.sdk.platformtools.m2.j(finderVideoView.f179440e, "%s deal moov ready moovPos %d, timeDuration %d, cdnMediaId %s isPreparedMoovReadyResult:%s", finderVideoView.N(), Long.valueOf(j16), Integer.valueOf(finderVideoView.f67527t1), finderVideoView.f67533y0, Boolean.valueOf(z17));
                if (finderVideoView.f67527t1 != 0) {
                    com.tencent.mm.sdk.platformtools.m2.s(finderVideoView.f179440e, "moov had callback, do nothing.", null);
                } else {
                    com.tencent.mm.pluginsdk.ui.i3 i3Var = finderVideoView.R;
                    if (i3Var.f180437m == 0) {
                        boolean z18 = x8.f182599a;
                        i3Var.f180437m = System.currentTimeMillis();
                    }
                    try {
                        ez0.f fVar = finderVideoView.f67526s1;
                        int i16 = 1;
                        if (fVar == null) {
                            com.tencent.mm.sdk.platformtools.m2.s(finderVideoView.f179440e, "%s parser is null, thread is error.", finderVideoView.N());
                        } else if (z17 || fVar.a(finderVideoView.f67521l1, j16)) {
                            finderVideoView.f67527t1 = finderVideoView.f67526s1.c();
                            com.tencent.mm.sdk.platformtools.m2.j(finderVideoView.f179440e, "%s mp4 parse moov success. duration %d cdnMediaId %s ", finderVideoView.N(), Integer.valueOf(finderVideoView.f67527t1), finderVideoView.f67533y0);
                            if (finderVideoView.b0(0)) {
                                finderVideoView.g0();
                            }
                            if (finderVideoView.f67528u1 != -1) {
                                i16 = 2;
                            }
                            finderVideoView.f67525r1 = i16;
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.s(finderVideoView.f179440e, "%s mp4 parse moov error. cdnMediaId %s", finderVideoView.N(), finderVideoView.f67533y0);
                            finderVideoView.f67531x0.a(finderVideoView.f67533y0, 0, -1);
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n(finderVideoView.f179440e, e16, "%s deal moov ready error [%s]", finderVideoView.N(), finderVideoView.f67533y0);
                    }
                }
            }
            oa oaVar = g4Var.f318949d;
            if (oaVar != null) {
                oaVar.z((int) j16, (int) this.f318928g, g4Var.f318951f, this.f318930i);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoDownloader", "onMoovReady man " + cVar + " mediaId: " + this.f318926e, null);
        }
        return oh5.f0.f319900a;
    }
}
