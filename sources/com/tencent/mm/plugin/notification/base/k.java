package com.tencent.mm.plugin.notification.base;

import java.util.ArrayList;

/* loaded from: classes13.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f143624a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public int f143625b;

    public k() {
        this.f143625b = 0;
        this.f143625b = 0;
    }

    public g73.a a() {
        g73.a aVar = g73.a.f236579c;
        if (!this.f143624a.isEmpty() && this.f143625b < this.f143624a.size()) {
            aVar = (g73.a) this.f143624a.get(this.f143625b);
        }
        long j16 = aVar.f236580a;
        this.f143624a.size();
        this.f143625b++;
        return aVar;
    }

    public int b() {
        return this.f143624a.size();
    }
}
