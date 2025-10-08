package xh0;

import wq4.jp1;

/* loaded from: classes3.dex */
public final class g0 {

    /* renamed from: a */
    public String f423640a;

    /* renamed from: b */
    public final String f423641b;

    /* renamed from: c */
    public final long f423642c;

    /* renamed from: d */
    public final long f423643d;

    /* renamed from: e */
    public final long f423644e;

    /* renamed from: f */
    public final jp1 f423645f;

    public g0(String streamId, String anchorNickName, long j16, long j17, long j18, jp1 jp1Var) {
        kotlin.jvm.internal.o.g(streamId, "streamId");
        kotlin.jvm.internal.o.g(anchorNickName, "anchorNickName");
        this.f423640a = streamId;
        this.f423641b = anchorNickName;
        this.f423642c = j16;
        this.f423643d = j17;
        this.f423644e = j18;
        this.f423645f = jp1Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return kotlin.jvm.internal.o.b(this.f423640a, g0Var.f423640a) && kotlin.jvm.internal.o.b(this.f423641b, g0Var.f423641b) && this.f423642c == g0Var.f423642c && this.f423643d == g0Var.f423643d && this.f423644e == g0Var.f423644e && kotlin.jvm.internal.o.b(this.f423645f, g0Var.f423645f);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f423640a.hashCode() * 31) + this.f423641b.hashCode()) * 31) + Long.hashCode(this.f423642c)) * 31) + Long.hashCode(this.f423643d)) * 31) + Long.hashCode(this.f423644e)) * 31;
        jp1 jp1Var = this.f423645f;
        return iHashCode + (jp1Var == null ? 0 : jp1Var.hashCode());
    }

    public String toString() {
        return "PlayerInfoData(streamId=" + this.f423640a + ", anchorNickName=" + this.f423641b + ", liveId=" + this.f423642c + ", feedId=" + this.f423643d + ", enterLiveTs=" + this.f423644e + ", liveInfo=" + this.f423645f + ')';
    }
}
