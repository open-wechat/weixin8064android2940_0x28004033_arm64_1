package com.tencent.mm.plugin.wallet.balance.model.lqt;

import com.tencent.mm.plugin.wallet.balance.ui.lqt.d7;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f167616d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f167617e;

    public h0(l0 l0Var, String str) {
        this.f167617e = l0Var;
        this.f167616d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        Iterator it = this.f167617e.f167661p.iterator();
        while (it.hasNext()) {
            ((d7) ((k0) it.next())).a(true, this.f167616d);
        }
    }
}
