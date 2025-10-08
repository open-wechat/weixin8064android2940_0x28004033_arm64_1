package com.tencent.mm.ipcinvoker;

/* loaded from: classes12.dex */
public abstract class x implements r {

    /* renamed from: d, reason: collision with root package name */
    public final String f64467d;

    public x(String str) {
        this.f64467d = str;
        nh5.a.d(null, str);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof x)) {
            return false;
        }
        return this.f64467d.equals(((x) obj).f64467d);
    }
}
