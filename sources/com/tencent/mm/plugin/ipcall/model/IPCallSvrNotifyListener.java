package com.tencent.mm.plugin.ipcall.model;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.IPCallSvrNotifyEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.p25;
import wq4.y25;

/* loaded from: classes13.dex */
public class IPCallSvrNotifyListener extends IListener<IPCallSvrNotifyEvent> {

    /* renamed from: d, reason: collision with root package name */
    public q f133990d;

    public IPCallSvrNotifyListener() {
        super(b0.f50648d);
        this.__eventId = -303045513;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        byte[] bArr;
        IPCallSvrNotifyEvent iPCallSvrNotifyEvent = (IPCallSvrNotifyEvent) iEvent;
        if ((iPCallSvrNotifyEvent instanceof IPCallSvrNotifyEvent) && (bArr = iPCallSvrNotifyEvent.f51787g.f213916a) != null && bArr.length > 0 && bArr[0] == 101) {
            int length = bArr.length - 1;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 1, bArr2, 0, length);
            try {
                p25 p25Var = (p25) new p25().parseFrom(bArr2);
                int i16 = p25Var.f407012d;
                LinkedList linkedList = p25Var.f407014f;
                if (linkedList != null) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        int i17 = ((y25) it.next()).f414857d;
                    }
                }
                q qVar = this.f133990d;
                if (qVar != null) {
                    ((az2.e) qVar).f368056d.b(8, p25Var, 0, 0);
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.IPCallSvrNotifyListener", "parse PstnNotify error: %s", e16.getMessage());
            }
        }
        return false;
    }
}
