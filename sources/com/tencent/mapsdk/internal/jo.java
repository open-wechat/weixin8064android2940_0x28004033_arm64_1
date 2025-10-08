package com.tencent.mapsdk.internal;

import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class jo extends jm {

    /* renamed from: a, reason: collision with root package name */
    private ArrayList<jm> f31480a;

    private jo(ArrayList<jm> arrayList) {
        this.f31480a = arrayList;
    }

    @Override // com.tencent.mapsdk.internal.jm
    public final boolean a(jp jpVar) {
        if (this.f31480a.isEmpty()) {
            return true;
        }
        jm jmVar = this.f31480a.get(0);
        if (jmVar.a(jpVar)) {
            this.f31480a.remove(jmVar);
        }
        return this.f31480a.isEmpty();
    }
}
