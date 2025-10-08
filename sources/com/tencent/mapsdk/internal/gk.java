package com.tencent.mapsdk.internal;

import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class gk {

    /* renamed from: a, reason: collision with root package name */
    private ArrayList<gj> f31029a = new ArrayList<>();

    private gj a(int i16) {
        return this.f31029a.get(i16);
    }

    private int b() {
        return this.f31029a.size();
    }

    public final void a(gj gjVar) {
        this.f31029a.add(gjVar);
    }

    private void a(gk gkVar) {
        this.f31029a.addAll(gkVar.f31029a);
    }

    public final float[] a() {
        float[] fArr = new float[this.f31029a.size() * 3];
        for (int i16 = 0; i16 < this.f31029a.size(); i16++) {
            int i17 = i16 * 3;
            fArr[i17 + 0] = this.f31029a.get(i16).f31025a;
            fArr[i17 + 1] = this.f31029a.get(i16).f31026b;
            fArr[i17 + 2] = this.f31029a.get(i16).f31027c;
        }
        return fArr;
    }
}
