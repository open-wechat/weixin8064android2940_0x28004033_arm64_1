package com.tencent.mm.pluginsdk.ui;

/* loaded from: classes4.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f179612d;

    public b(AbstractVideoView abstractVideoView) {
        this.f179612d = abstractVideoView;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractVideoView abstractVideoView = this.f179612d;
        try {
            abstractVideoView.W(0);
            abstractVideoView.X(abstractVideoView.isPlaying());
        } catch (Throwable unused) {
        }
    }
}
