package com.tencent.mm.pluginsdk.ui;

/* loaded from: classes4.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f179619d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f179620e;

    public c(AbstractVideoView abstractVideoView, int i16) {
        this.f179620e = abstractVideoView;
        this.f179619d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractVideoView abstractVideoView = this.f179620e;
        abstractVideoView.D = true;
        int i16 = this.f179619d;
        abstractVideoView.W(i16);
        abstractVideoView.a(i16, true);
        abstractVideoView.D = false;
    }
}
