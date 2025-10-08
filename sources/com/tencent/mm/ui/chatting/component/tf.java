package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class tf extends de5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ uf f188141e;

    public tf(uf ufVar) {
        this.f188141e = ufVar;
    }

    @Override // de5.g
    public String getKey() {
        return "RedPacketPreviewCancelRunnable";
    }

    @Override // java.lang.Runnable
    public void run() {
        ((rd5.t0) rd5.t0.f344539d).B(new sf(this));
    }
}
