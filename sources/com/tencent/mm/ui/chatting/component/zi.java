package com.tencent.mm.ui.chatting.component;

import android.os.Looper;
import android.util.Pair;
import com.tencent.mm.autogen.events.VoicePlayStopEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public class zi implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f188420d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f188421e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ bj f188422f;

    public zi(bj bjVar, int i16, com.tencent.mm.storage.i8 i8Var) {
        this.f188422f = bjVar;
        this.f188420d = i16;
        this.f188421e = i8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Pair pair;
        synchronized (this.f188422f) {
            Iterator it = bj.f187138t.entrySet().iterator();
            pair = it.hasNext() ? (Pair) ((Map.Entry) it.next()).getValue() : null;
        }
        if (pair != null) {
            bj bjVar = this.f188422f;
            if (bjVar.f187143f) {
                bjVar.i0(4);
            }
            this.f188422f.l0((com.tencent.mm.storage.i8) pair.first, false, ((Integer) pair.second).intValue(), 0);
            return;
        }
        if (this.f188420d != -1) {
            com.tencent.mm.storage.i8 item = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f188422f.f186947d.f315255c.a(hx4.w.class))).getItem(this.f188420d + 1);
            if (item != null && item.e3() && item.J0() == 0) {
                bj bjVar2 = this.f188422f;
                if (bjVar2.f187145h) {
                    bjVar2.f187145h = false;
                    bjVar2.i0(2);
                    new VoicePlayStopEvent().b(Looper.getMainLooper());
                    return;
                }
            }
            if (item != null && item.e3() && item.J0() == 0 && !dw0.x0.n(item)) {
                bj bjVar3 = this.f188422f;
                if (!bjVar3.f187143f) {
                    ((ArrayList) bjVar3.f187146i).add(Long.valueOf(this.f188421e.getMsgId()));
                }
                bj bjVar4 = this.f188422f;
                bjVar4.f187143f = true;
                ((ArrayList) bjVar4.f187146i).add(Long.valueOf(item.getMsgId()));
                dw0.x0.q(item);
                this.f188422f.l0(item, false, this.f188420d + 1, 0);
                return;
            }
            this.f188422f.i0(0);
        }
        new VoicePlayStopEvent().b(Looper.getMainLooper());
    }
}
