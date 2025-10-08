package com.tencent.mm.sdk.platformtools;

import android.telephony.PhoneStateListener;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class m5 extends PhoneStateListener {

    /* renamed from: a */
    public final /* synthetic */ p5 f182339a;

    public m5(p5 p5Var, k5 k5Var) {
        this.f182339a = p5Var;
    }

    @Override // android.telephony.PhoneStateListener
    public void onCallStateChanged(int i16, String str) {
        ArrayList arrayList;
        synchronized (this.f182339a.f182423d) {
            arrayList = new ArrayList(this.f182339a.f182423d);
        }
        m2.j("MicroMsg.PhoneStatusWatcher", "onCallStateChanged state: %d", Integer.valueOf(i16));
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((l5) it.next()).a(i16);
            }
        }
        for (zq.q qVar : ((zq.c) zq.g.f(n5.class)).all()) {
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((da3.n0) ((n5) ((zq.n) qVar.get()))).b(i16);
            }
        }
        super.onCallStateChanged(i16, str);
    }
}
