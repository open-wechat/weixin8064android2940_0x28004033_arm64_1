package com.tencent.mm.plugin.expansions;

import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.Callable;

/* loaded from: classes10.dex */
public class j implements Callable {

    /* renamed from: d */
    public final /* synthetic */ IBinder f94210d;

    /* renamed from: e */
    public final /* synthetic */ Integer f94211e;

    public j(k kVar, IBinder iBinder, Integer num) {
        this.f94210d = iBinder;
        this.f94211e = num;
    }

    @Override // java.util.concurrent.Callable
    public Object call() throws RemoteException {
        try {
            new Messenger(this.f94210d).send(Message.obtain((Handler) null, this.f94211e.intValue()));
        } catch (RemoteException e16) {
            m2.s("MicroMsg.exp.ExpansionsGlobal", "send message error: " + e16.getMessage(), null);
        }
        return null;
    }
}
