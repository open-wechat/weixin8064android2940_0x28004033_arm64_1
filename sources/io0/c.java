package io0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class c extends Handler {

    /* renamed from: a */
    public final /* synthetic */ d f271471a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Looper looper) {
        super(looper);
        this.f271471a = dVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        String str;
        o.g(msg, "msg");
        if (msg.what != 100 || (str = (String) msg.obj) == null) {
            return;
        }
        d dVar = this.f271471a;
        dVar.getClass();
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        messageObtain.obj = str;
        dVar.f271474c.sendMessageDelayed(messageObtain, 30L);
        ConcurrentHashMap concurrentHashMap = dVar.f271473b;
        b bVar = (b) concurrentHashMap.get(str);
        if (bVar == null) {
            bVar = new b(0.0f, 0.0f, false, 4, null);
        }
        b bVar2 = bVar;
        float f16 = bVar2.f271469b + 0.02f;
        concurrentHashMap.put(str, b.a(bVar2, 0.0f, f16 > 1.0f ? 1.0f : f16, false, 5, null));
        dVar.a();
    }
}
