package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Message;

/* loaded from: classes8.dex */
public final class jx implements v21.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qy f126819a;

    public jx(qy qyVar) {
        this.f126819a = qyVar;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        StringBuilder sb6 = new StringBuilder("set AVTransportURI fail ");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f388634c) : null);
        com.tencent.mm.sdk.platformtools.m2.e("FinderProjectionScreenUIC", sb6.toString(), null);
        qy qyVar = this.f126819a;
        Message messageObtainMessage = ((com.tencent.mm.sdk.platformtools.q3) ((oh5.n) qyVar.f127554v).getValue()).obtainMessage(7);
        messageObtainMessage.arg1 = eVar != null ? eVar.f388634c : 0;
        messageObtainMessage.sendToTarget();
        qy.C3(qyVar, false);
    }

    @Override // v21.a
    public void b(w21.e eVar) {
        qy qyVar = this.f126819a;
        t21.h hVar = qyVar.f127555w;
        if (hVar != null) {
            hVar.f360321e.f360333a = t21.j.Transitioning;
        }
        qyVar.getClass();
        ah0.v.V(new ux(hVar, qyVar));
        t21.h hVar2 = qyVar.f127555w;
        if (hVar2 != null) {
            hVar2.c(new ix(qyVar));
        }
    }
}
