package com.tencent.mm.plugin.wallet.balance.model.lqt;

import com.tencent.mm.plugin.wallet.balance.ui.lqt.d7;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f167624d;

    public i0(l0 l0Var) {
        this.f167624d = l0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        Iterator it = this.f167624d.f167661p.iterator();
        while (it.hasNext()) {
            ((d7) ((k0) it.next())).a(false, "");
        }
    }
}
