package com.tencent.mm.pluginsdk.ui;

import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar;

/* loaded from: classes4.dex */
public class h implements oq3.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f180411d;

    public h(AbstractVideoView abstractVideoView) {
        this.f180411d = abstractVideoView;
    }

    @Override // oq3.e
    public void a(int i16) {
        double d16 = i16;
        AbstractVideoView abstractVideoView = this.f180411d;
        if (abstractVideoView.a(d16, true)) {
            com.tencent.mm.sdk.platformtools.m2.j(abstractVideoView.f179439d, "onSeekTo, startTimer", null);
            abstractVideoView.U(false);
        }
        VideoPlayerSeekBar videoPlayerSeekBar = abstractVideoView.f179447o;
        if (videoPlayerSeekBar != null) {
            videoPlayerSeekBar.setIsPlay(true);
        }
    }

    @Override // oq3.e
    public void b() {
    }

    @Override // oq3.e
    public void d(int i16) {
    }
}
