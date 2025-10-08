package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class cl implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vk f187220d;

    public cl(vk vkVar) {
        this.f187220d = vkVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        vk vkVar = this.f187220d;
        if (vkVar.f188264q.get()) {
            return;
        }
        vkVar.u0();
        vkVar.f188266s = false;
    }
}
