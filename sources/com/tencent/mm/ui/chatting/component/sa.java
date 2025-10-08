package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class sa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pb f188079d;

    public sa(pb pbVar) {
        this.f188079d = pbVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object[] objArr = new Object[1];
        pb pbVar = this.f188079d;
        Thread thread = pbVar.f187942x;
        objArr[0] = thread != null ? Boolean.valueOf(thread.isAlive()) : "null";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsComponet", "getRecentToolsThread interrupt() %s", objArr);
        Thread thread2 = pbVar.f187942x;
        if (thread2 == null || !thread2.isAlive()) {
            return;
        }
        pbVar.f187942x.interrupt();
    }
}
