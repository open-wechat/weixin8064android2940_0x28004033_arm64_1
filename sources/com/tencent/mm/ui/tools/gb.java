package com.tencent.mm.ui.tools;

/* loaded from: classes3.dex */
public class gb implements oq3.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f197145d;

    public gb(ShowVideoUI showVideoUI) {
        this.f197145d = showVideoUI;
    }

    @Override // oq3.e
    public void a(int i16) {
        ShowVideoUI showVideoUI = this.f197145d;
        if (!showVideoUI.A.e()) {
            showVideoUI.A.prepare();
        } else {
            showVideoUI.A.a(i16 * 1000, true);
            showVideoUI.A.setOnSeekCompleteCallback(new fb(this));
        }
    }

    @Override // oq3.e
    public void b() {
    }

    @Override // oq3.e
    public void d(int i16) {
        ShowVideoUI showVideoUI = this.f197145d;
        showVideoUI.A.a(i16 * 1000, false);
        if (showVideoUI.A.isPlaying()) {
            showVideoUI.A.pause();
        }
    }
}
