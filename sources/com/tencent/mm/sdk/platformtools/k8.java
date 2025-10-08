package com.tencent.mm.sdk.platformtools;

import android.os.SystemClock;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class k8 {

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f182311a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f182312b;

    public k8(String str, String str2) {
        ArrayList arrayList = this.f182311a;
        if (arrayList == null) {
            this.f182311a = new ArrayList();
            this.f182312b = new ArrayList();
        } else {
            arrayList.clear();
            this.f182312b.clear();
        }
        a(null);
    }

    public void a(String str) {
        this.f182311a.add(Long.valueOf(SystemClock.elapsedRealtime()));
        this.f182312b.add(str);
    }

    public void b() {
        ((Long) this.f182311a.get(0)).longValue();
        for (int i16 = 1; i16 < this.f182311a.size(); i16++) {
            ((Long) this.f182311a.get(i16)).longValue();
            ((Long) this.f182311a.get(i16 - 1)).longValue();
        }
    }
}
