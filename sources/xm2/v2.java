package xm2;

import com.tencent.mm.plugin.finder.video.FinderLiveCardMediaLayout;
import java.util.Iterator;
import wq4.q04;

/* loaded from: classes2.dex */
public final class v2 implements u8 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCardMediaLayout f425229d;

    public v2(FinderLiveCardMediaLayout finderLiveCardMediaLayout) {
        this.f425229d = finderLiveCardMediaLayout;
    }

    @Override // xm2.pa
    public void A(ha haVar, b74.a aVar) {
        if (haVar != null) {
            dl2.w wVar = dl2.w.f214876a;
            sf2.d3 d3VarC = dl2.w.c(wVar, haVar.f424937c, false, false, false, 14, null);
            if (!d3VarC.field_hasPlayed) {
                d3VarC.field_hasPlayed = true;
                String field_mediaId = d3VarC.field_mediaId;
                kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
                sf2.d3 d3VarC2 = dl2.w.c(wVar, field_mediaId, false, false, false, 14, null);
                d3VarC2.field_hasPlayed = true;
                wVar.i(field_mediaId, d3VarC2, false);
            }
            g42.g videoPlayBehavior = this.f425229d.getVideoPlayBehavior();
            if (videoPlayBehavior != null) {
                long id6 = haVar.f424940f.getId();
                oe2.s4 video = haVar.f424939e;
                kotlin.jvm.internal.o.g(video, "video");
                g42.f fVar = new g42.f(6);
                fVar.f236022j = id6;
                fVar.f236018f = haVar.f424938d;
                fVar.f236019g = video;
                fVar.f236034v = aVar;
                ((g42.h) videoPlayBehavior).f236039a.a(fVar);
            }
        }
    }

    @Override // xm2.pa
    public void C(q04 q04Var, long j16) {
        FinderLiveCardMediaLayout finderLiveCardMediaLayout = this.f425229d;
        m7 playInfo = finderLiveCardMediaLayout.getPlayInfo();
        if (playInfo != null) {
            fk2.g5 g5Var = fk2.g5.f230342a;
            oe2.p4 p4Var = playInfo.f425063c;
            String string = p4Var.f319079e.getString(9);
            if (string == null) {
                string = "";
            }
            g5Var.a(string, true);
            StringBuilder sb6 = new StringBuilder("[onFirstFrameUpdate] videoView=");
            o9 videoView = finderLiveCardMediaLayout.getVideoView();
            sb6.append(videoView != null ? Integer.valueOf(videoView.hashCode()) : null);
            sb6.append(" mediaId=");
            sb6.append(playInfo.f425062b);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveCardMediaLayout", sb6.toString(), null);
            s65.a1.f(new z2(finderLiveCardMediaLayout, "onFirstFrameDraw"));
            g42.g videoPlayBehavior = finderLiveCardMediaLayout.getVideoPlayBehavior();
            if (videoPlayBehavior != null) {
                long expectId = playInfo.f425061a.getExpectId();
                q04 q04Var2 = p4Var.f319079e;
                g42.f fVar = new g42.f(12);
                fVar.f236018f = q04Var2;
                fVar.f236022j = expectId;
                fVar.f236019g = p4Var;
                fVar.f236032t = j16;
                ((g42.h) videoPlayBehavior).f236039a.a(fVar);
            }
        }
    }

    @Override // xm2.pa
    public void E(q04 q04Var) {
    }

    @Override // xm2.pa
    public void G(q04 q04Var, b74.a aVar) {
        FinderLiveCardMediaLayout finderLiveCardMediaLayout = this.f425229d;
        m7 playInfo = finderLiveCardMediaLayout.getPlayInfo();
        if (playInfo != null) {
            g42.g videoPlayBehavior = finderLiveCardMediaLayout.getVideoPlayBehavior();
            if (videoPlayBehavior != null) {
                long expectId = playInfo.f425061a.getExpectId();
                oe2.p4 p4Var = playInfo.f425063c;
                ((g42.h) videoPlayBehavior).a(expectId, p4Var.f319079e, playInfo.f425065e, p4Var, aVar);
            }
            Iterator it = finderLiveCardMediaLayout.getVideoCallBackList().iterator();
            while (it.hasNext()) {
                ((p9) it.next()).onVideoPause();
            }
        }
    }

    @Override // xm2.pa
    public void H(q04 q04Var, long j16, aq2.a aVar) {
    }

    @Override // xm2.pa
    public void b(float f16) {
    }

    @Override // xm2.u8
    public void c(b74.i data) {
        kotlin.jvm.internal.o.g(data, "data");
    }

    @Override // xm2.pa
    public void d(q04 q04Var) {
    }

    @Override // xm2.pa
    public void g(q04 q04Var, ha haVar, int i16, b74.d dVar) {
    }

    @Override // xm2.u8
    public void i(b74.c data) {
        kotlin.jvm.internal.o.g(data, "data");
    }

    @Override // xm2.pa
    public void j(q04 q04Var, b74.s sVar) {
    }

    @Override // xm2.pa
    public void p(q04 q04Var, ha haVar, int i16) {
    }

    @Override // xm2.pa
    public void s(q04 q04Var, long j16, long j17) {
    }

    @Override // xm2.pa
    public void t(q04 q04Var, ha haVar, int i16) {
    }

    @Override // xm2.u8
    public void w(b74.p data) {
        kotlin.jvm.internal.o.g(data, "data");
    }

    @Override // xm2.pa
    public void x(q04 q04Var) {
        FinderLiveCardMediaLayout finderLiveCardMediaLayout = this.f425229d;
        m7 playInfo = finderLiveCardMediaLayout.getPlayInfo();
        if (playInfo != null) {
            g42.g videoPlayBehavior = finderLiveCardMediaLayout.getVideoPlayBehavior();
            if (videoPlayBehavior != null) {
                long expectId = playInfo.f425061a.getExpectId();
                oe2.p4 p4Var = playInfo.f425063c;
                q04 q04Var2 = p4Var.f319079e;
                g42.f fVar = new g42.f(1);
                fVar.f236018f = q04Var2;
                fVar.f236019g = p4Var;
                fVar.f236022j = expectId;
                fVar.f236024l = playInfo.f425065e;
                ((g42.h) videoPlayBehavior).f236039a.a(fVar);
            }
            Iterator it = finderLiveCardMediaLayout.getVideoCallBackList().iterator();
            while (it.hasNext()) {
                ((p9) it.next()).onVideoPlay();
            }
        }
    }

    @Override // xm2.pa
    public void y(q04 q04Var, int i16, int i17, b74.q qVar) {
    }
}
