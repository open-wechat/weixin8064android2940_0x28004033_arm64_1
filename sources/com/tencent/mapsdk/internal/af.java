package com.tencent.mapsdk.internal;

import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public final class af {

    /* renamed from: a, reason: collision with root package name */
    public al f30296a;

    public af(al alVar) {
        this.f30296a = alVar;
    }

    private void a() {
        if (this.f30296a != null) {
            this.f30296a = null;
        }
    }

    private WeakReference<bu> b() {
        al alVar = this.f30296a;
        if (alVar == null) {
            return null;
        }
        return alVar.C();
    }
}
