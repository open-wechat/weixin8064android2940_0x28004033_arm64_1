package com.tencent.mm.modelimage;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes7.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final long f66953a;

    /* renamed from: b, reason: collision with root package name */
    public final long f66954b;

    /* renamed from: c, reason: collision with root package name */
    public final String f66955c;

    /* renamed from: d, reason: collision with root package name */
    public final int f66956d;

    /* renamed from: f, reason: collision with root package name */
    public List f66958f;

    /* renamed from: g, reason: collision with root package name */
    public int f66959g = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f66957e = 0;

    public k(long j16, long j17, String str, int i16) {
        this.f66953a = j16;
        this.f66954b = j17;
        this.f66955c = str;
        this.f66956d = i16;
    }

    public boolean a(d30.a0 a0Var, Object obj) {
        if (this.f66958f == null) {
            this.f66958f = Collections.synchronizedList(new LinkedList());
        }
        l lVar = new l(a0Var, obj);
        if (this.f66958f.contains(lVar)) {
            return false;
        }
        this.f66958f.add(lVar);
        return true;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kVar.f66953a == this.f66953a && kVar.f66954b == this.f66954b && Objects.equals(kVar.f66955c, this.f66955c) && kVar.f66956d == this.f66956d;
    }

    public int hashCode() {
        if (this.f66959g == 0) {
            this.f66959g = (this.f66953a + "_" + this.f66954b + "_" + this.f66955c + "_" + this.f66956d).hashCode();
        }
        return this.f66959g;
    }
}
