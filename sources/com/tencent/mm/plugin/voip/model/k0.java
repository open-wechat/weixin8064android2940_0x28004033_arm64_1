package com.tencent.mm.plugin.voip.model;

/* loaded from: classes13.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f166643a;

    /* renamed from: b, reason: collision with root package name */
    public final long f166644b;

    /* renamed from: c, reason: collision with root package name */
    public final long f166645c;

    /* renamed from: d, reason: collision with root package name */
    public final String f166646d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f166647e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f166648f;

    public k0(long j16, long j17, long j18, String str, boolean z16, boolean z17) {
        this.f166643a = j16;
        this.f166644b = j17;
        this.f166645c = j18;
        this.f166646d = str;
        this.f166647e = z16;
        this.f166648f = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.f166643a == k0Var.f166643a && this.f166644b == k0Var.f166644b && this.f166645c == k0Var.f166645c && kotlin.jvm.internal.o.b(this.f166646d, k0Var.f166646d) && this.f166647e == k0Var.f166647e && this.f166648f == k0Var.f166648f;
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.f166643a) * 31) + Long.hashCode(this.f166644b)) * 31) + Long.hashCode(this.f166645c)) * 31;
        String str = this.f166646d;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.f166647e)) * 31) + Boolean.hashCode(this.f166648f);
    }

    public String toString() {
        return "VoIPInfo(roomId=" + this.f166643a + ", roomKey=" + this.f166644b + ", inviteId=" + this.f166645c + ", talkerName=" + this.f166646d + ", videoRoom=" + this.f166647e + ", outCall=" + this.f166648f + ')';
    }
}
