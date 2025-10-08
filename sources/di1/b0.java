package di1;

import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendMusicList;

/* loaded from: classes9.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewRecommendMusicList f211622d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(AudioPanelTaskBarViewRecommendMusicList audioPanelTaskBarViewRecommendMusicList) {
        super(0);
        this.f211622d = audioPanelTaskBarViewRecommendMusicList;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() throws android.content.res.Resources.NotFoundException {
        /*
            r7 = this;
            int r0 = com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendMusicList.f87580z
            com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendMusicList r0 = r7.f211622d
            boolean r1 = r0.t()
            r2 = 1
            r1 = r1 ^ r2
            android.content.res.Resources r3 = r0.getResources()
            r4 = 2131773166(0x7f1046ee, float:1.9177712E38)
            java.lang.String r3 = r3.getString(r4)
            android.widget.TextView r4 = r0.f87583r
            r5 = 0
            if (r4 == 0) goto L93
            r4.setText(r3)
            if (r1 == 0) goto L2e
            android.content.res.Resources r3 = r4.getResources()
            r6 = 2131099717(0x7f060045, float:1.7811795E38)
            int r3 = r3.getColor(r6)
            r4.setTextColor(r3)
            goto L3c
        L2e:
            android.content.res.Resources r3 = r4.getResources()
            r6 = 2131099725(0x7f06004d, float:1.7811811E38)
            int r3 = r3.getColor(r6)
            r4.setTextColor(r3)
        L3c:
            java.lang.String r3 = com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendMusicList.p(r0)
            com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendMusicList.s(r0, r3, r1)
            gf5.jx r3 = r0.f87586u
            gf5.kb0 r4 = r0.f87585t
            if (r4 == 0) goto L4e
            java.lang.String r4 = f74.u4.d(r4)
            goto L4f
        L4e:
            r4 = r5
        L4f:
            if (r4 == 0) goto L59
            int r4 = r4.length()
            if (r4 != 0) goto L58
            goto L59
        L58:
            r2 = 0
        L59:
            if (r2 != 0) goto L64
            gf5.kb0 r2 = r0.f87585t
            if (r2 == 0) goto L78
            java.lang.String r2 = f74.u4.d(r2)
            goto L7a
        L64:
            if (r3 == 0) goto L78
            gf5.xx r2 = r3.e()
            if (r2 == 0) goto L78
            java.util.LinkedList r2 = r2.f246232e
            if (r2 == 0) goto L78
            java.lang.Object r2 = ph5.n0.X(r2)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L7a
        L78:
            java.lang.String r2 = ""
        L7a:
            java.lang.String r3 = "updateRecommendCover: "
            java.lang.String r3 = r3.concat(r2)
            java.lang.String r4 = "MicroMsg.AudioPanelTaskBarViewRecommendMusicList"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r3, r5)
            com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendMusicList.r(r0, r2, r1)
            vj.ka r1 = r0.getMCurrentPlayState()
            r0.n(r1)
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        L93:
            java.lang.String r0 = "recommendTitle"
            kotlin.jvm.internal.o.o(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: di1.b0.invoke():java.lang.Object");
    }
}
