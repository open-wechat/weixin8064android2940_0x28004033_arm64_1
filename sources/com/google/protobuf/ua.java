package com.google.protobuf;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes14.dex */
public final class ua {

    /* renamed from: a, reason: collision with root package name */
    public List f27202a;

    /* renamed from: b, reason: collision with root package name */
    public List f27203b;

    /* renamed from: c, reason: collision with root package name */
    public List f27204c;

    /* renamed from: d, reason: collision with root package name */
    public List f27205d;

    /* renamed from: e, reason: collision with root package name */
    public List f27206e;

    static {
        ta taVar = new ta();
        taVar.f27174a = new ua(null);
        taVar.a();
    }

    public ua(ra raVar) {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ua)) {
            return false;
        }
        ua uaVar = (ua) obj;
        return Arrays.equals(new Object[]{this.f27202a, this.f27203b, this.f27204c, this.f27205d, this.f27206e}, new Object[]{uaVar.f27202a, uaVar.f27203b, uaVar.f27204c, uaVar.f27205d, uaVar.f27206e});
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f27202a, this.f27203b, this.f27204c, this.f27205d, this.f27206e});
    }
}
