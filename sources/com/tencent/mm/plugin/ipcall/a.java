package com.tencent.mm.plugin.ipcall;

import com.tencent.mm.autogen.events.GetMFriendEvent;

/* loaded from: classes7.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f133964d;

    public a(c cVar) {
        this.f133964d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        GetMFriendEvent getMFriendEvent = new GetMFriendEvent();
        getMFriendEvent.f51750g.f212799a = 2;
        getMFriendEvent.e();
        System.currentTimeMillis();
        this.f133964d.getClass();
    }
}
