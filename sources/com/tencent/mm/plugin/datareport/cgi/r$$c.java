package com.tencent.mm.plugin.datareport.cgi;

/* loaded from: classes12.dex */
public final /* synthetic */ class r$$c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f91323d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f91324e;

    public /* synthetic */ r$$c(r rVar, q qVar) {
        this.f91323d = rVar;
        this.f91324e = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r rVar = this.f91323d;
        q qVar = this.f91324e;
        synchronized (rVar.f91314d) {
            rVar.f91315e.add(qVar);
        }
    }
}
