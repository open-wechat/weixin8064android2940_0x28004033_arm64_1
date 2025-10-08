package com.tencent.liteav.base.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes13.dex */
public final class t extends Handler {

    /* renamed from: a, reason: collision with root package name */
    private int f27998a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f27999b;

    /* renamed from: c, reason: collision with root package name */
    private final a f28000c;

    public interface a {
        void onTimeout();
    }

    public t(Looper looper, a aVar) {
        super(looper);
        this.f27999b = false;
        this.f28000c = aVar;
    }

    public final synchronized void a(int i16) {
        a();
        this.f27998a = i16;
        this.f27999b = true;
        sendEmptyMessageDelayed(0, 0L);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        synchronized (this) {
            if (this.f27999b) {
                removeMessages(0);
                sendEmptyMessageDelayed(0, this.f27998a);
                a aVar = this.f28000c;
                if (aVar != null) {
                    aVar.onTimeout();
                }
            }
        }
    }

    public final synchronized void a() {
        while (hasMessages(0)) {
            removeMessages(0);
        }
        this.f27999b = false;
    }
}
