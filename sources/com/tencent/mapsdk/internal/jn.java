package com.tencent.mapsdk.internal;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class jn extends jm {

    /* renamed from: a, reason: collision with root package name */
    private ArrayList<jm> f31479a;

    private jn(ArrayList<jm> arrayList) {
        this.f31479a = arrayList;
    }

    @Override // com.tencent.mapsdk.internal.jm
    public final boolean a(jp jpVar) {
        if (this.f31479a.isEmpty()) {
            return true;
        }
        Iterator<jm> it = this.f31479a.iterator();
        while (it.hasNext()) {
            it.next().a(jpVar);
        }
        return true;
    }
}
