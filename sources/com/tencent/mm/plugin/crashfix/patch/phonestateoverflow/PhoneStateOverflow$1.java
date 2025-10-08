package com.tencent.mm.plugin.crashfix.patch.phonestateoverflow;

import android.telephony.PhoneStateListener;
import androidx.lifecycle.y;
import com.tencent.mm.autogen.events.TelePmEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.py;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
class PhoneStateOverflow$1 extends IListener<TelePmEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f91249d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneStateOverflow$1(e eVar, y yVar) {
        super(yVar);
        this.f91249d = eVar;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        py pyVar = ((TelePmEvent) iEvent).f52226g;
        if (pyVar.f213884c == 0) {
            PhoneStateListener phoneStateListener = pyVar.f213882a;
            int i16 = pyVar.f213883b;
            if (phoneStateListener instanceof c) {
                m2.j("MicroMsg.PhoneStateOverflow", "InnerPhoneStateListener come", null);
            } else if (phoneStateListener != null) {
                m2.j("MicroMsg.PhoneStateOverflow", "event id = %d, listener %d", Integer.valueOf(i16), Integer.valueOf(phoneStateListener.hashCode()));
                if (i16 == 0) {
                    e eVar = this.f91249d;
                    synchronized (eVar) {
                        Iterator it = ((ArrayList) eVar.f91260a).iterator();
                        while (it.hasNext()) {
                            d dVar = (d) it.next();
                            PhoneStateListener phoneStateListener2 = (PhoneStateListener) dVar.f91259b.get();
                            if (phoneStateListener2 == null) {
                                it.remove();
                            } else if (phoneStateListener2 == phoneStateListener) {
                                it.remove();
                                m2.j("MicroMsg.PhoneStateOverflow", "remove outter %d", Integer.valueOf(dVar.f91258a));
                            }
                        }
                    }
                } else {
                    new WeakReference(phoneStateListener);
                    StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                    String str = "";
                    if (stackTrace != null) {
                        for (int i17 = 0; i17 < stackTrace.length; i17++) {
                            str = str + stackTrace[i17].getClassName() + " " + stackTrace[i17].getMethodName() + ":" + stackTrace[i17].getLineNumber() + "\n";
                        }
                    }
                    this.f91249d.f91262c.post(new a(this, i16, phoneStateListener, str));
                }
            }
        }
        return false;
    }
}
