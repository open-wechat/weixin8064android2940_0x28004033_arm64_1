package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class xk implements com.tencent.mm.app.l2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vk f188351d;

    public xk(vk vkVar) {
        this.f188351d = vkVar;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        if (this.f188351d.f188262o) {
            ((rd5.t0) rd5.t0.f344539d).B(new wk(this));
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
    }
}
