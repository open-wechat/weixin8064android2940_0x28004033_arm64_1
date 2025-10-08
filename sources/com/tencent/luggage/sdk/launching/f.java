package com.tencent.luggage.sdk.launching;

import android.os.Looper;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;
import rd5.t0;

/* loaded from: classes8.dex */
public final class f extends h {

    /* renamed from: e, reason: collision with root package name */
    public final int f29129e;

    /* renamed from: f, reason: collision with root package name */
    public final String f29130f;

    /* renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f29131g = new AtomicBoolean(false);

    public f(int i16, String str) {
        this.f29129e = i16;
        this.f29130f = str;
    }

    @Override // com.tencent.luggage.sdk.launching.h
    public void a(Parcelable parcelable) {
        b(new OnWXAppResultXPCMessage(this.f29129e, 1, parcelable, null, null, 24, null));
    }

    public final void b(OnWXAppResultXPCMessage onWXAppResultXPCMessage) {
        String str = this.f29130f;
        if (str == null || str.length() == 0) {
            m2.e("MicroMsg.OnWXAppResultEventSender", "sendMessage, processName empty, message:" + onWXAppResultXPCMessage.f29118e, null);
            return;
        }
        if (!a3.r(this.f29130f)) {
            m2.e("MicroMsg.OnWXAppResultEventSender", "sendMessage, process dead, message:" + onWXAppResultXPCMessage.f29118e, null);
            return;
        }
        m2.j("MicroMsg.OnWXAppResultEventSender", "sendMessage, " + onWXAppResultXPCMessage.f29119f, null);
        e eVar = new e(this, onWXAppResultXPCMessage);
        boolean zG = d0.g(this.f29130f);
        if (!kotlin.jvm.internal.o.b(Looper.getMainLooper(), Looper.myLooper()) || zG) {
            eVar.invoke();
        } else {
            ((t0) t0.f344539d).p(new c(eVar));
        }
    }
}
