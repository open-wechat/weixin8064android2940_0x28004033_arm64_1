package kc1;

import defpackage.ChangeTranslateLanguageEventListenerProxy;

/* loaded from: classes6.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f288365d;

    public v(w wVar) {
        this.f288365d = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        defpackage.q qVar;
        i iVar = this.f288365d.f288366i;
        if (iVar == null || (qVar = iVar.f288341a) == null) {
            return;
        }
        ChangeTranslateLanguageEventListenerProxy.f7d.b(qVar);
    }
}
