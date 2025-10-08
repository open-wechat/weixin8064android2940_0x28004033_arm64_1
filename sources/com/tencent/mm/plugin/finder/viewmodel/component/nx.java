package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Message;

/* loaded from: classes8.dex */
public final class nx implements com.tencent.mm.sdk.platformtools.n3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qy f127230d;

    public nx(qy qyVar) {
        this.f127230d = qyVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        kotlin.jvm.internal.o.g(it, "it");
        if (it.what != 7) {
            return true;
        }
        qy qyVar = this.f127230d;
        t21.h hVar = qyVar.f127555w;
        if (hVar != null) {
            hVar.f360321e.f360333a = t21.j.Stopped;
        }
        if (hVar != null) {
            hVar.h();
        }
        t21.h hVar2 = qyVar.f127555w;
        if (hVar2 != null) {
            hVar2.i();
        }
        t21.h hVar3 = qyVar.f127555w;
        if (hVar3 == null) {
            return true;
        }
        hVar3.f360324h = null;
        return true;
    }
}
