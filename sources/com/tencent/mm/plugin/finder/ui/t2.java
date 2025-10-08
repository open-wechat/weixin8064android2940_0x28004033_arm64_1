package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.plugin.finder.storage.a30;

/* loaded from: classes9.dex */
public final class t2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a30 f122100d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t32.t f122101e;

    public t2(a30 a30Var, t32.t tVar) {
        this.f122100d = a30Var;
        this.f122101e = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a30 a30Var = this.f122100d;
        t32.t tVar = this.f122101e;
        if (a30Var.delete(tVar, true, "rowid", "senderUserName")) {
            a30Var.doNotify(tVar.field_sessionId, 6, tVar);
        }
    }
}
