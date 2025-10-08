package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.plugin.finder.storage.FeedData;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f97000a;

    /* renamed from: b, reason: collision with root package name */
    public long f97001b;

    /* renamed from: c, reason: collision with root package name */
    public String f97002c;

    /* renamed from: d, reason: collision with root package name */
    public FeedData f97003d;

    /* renamed from: e, reason: collision with root package name */
    public int f97004e;

    /* renamed from: f, reason: collision with root package name */
    public int f97005f;

    /* renamed from: g, reason: collision with root package name */
    public c75.s0 f97006g;

    /* renamed from: h, reason: collision with root package name */
    public sf2.j5 f97007h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f97008i;

    public q0(boolean z16, long j16, String mediaId, FeedData feedData, int i16, int i17, c75.s0 s0Var, sf2.j5 j5Var) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        this.f97000a = z16;
        this.f97001b = j16;
        this.f97002c = mediaId;
        this.f97003d = feedData;
        this.f97004e = i16;
        this.f97005f = i17;
        this.f97006g = s0Var;
        this.f97007h = j5Var;
        this.f97008i = new LinkedList();
    }

    public static q0 a(q0 q0Var, boolean z16, long j16, String str, FeedData feedData, int i16, int i17, c75.s0 s0Var, sf2.j5 j5Var, int i18, Object obj) {
        boolean z17 = (i18 & 1) != 0 ? q0Var.f97000a : z16;
        long j17 = (i18 & 2) != 0 ? q0Var.f97001b : j16;
        String mediaId = (i18 & 4) != 0 ? q0Var.f97002c : str;
        FeedData feedData2 = (i18 & 8) != 0 ? q0Var.f97003d : feedData;
        int i19 = (i18 & 16) != 0 ? q0Var.f97004e : i16;
        int i26 = (i18 & 32) != 0 ? q0Var.f97005f : i17;
        c75.s0 s0Var2 = (i18 & 64) != 0 ? q0Var.f97006g : s0Var;
        sf2.j5 j5Var2 = (i18 & 128) != 0 ? q0Var.f97007h : j5Var;
        q0Var.getClass();
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        return new q0(z17, j17, mediaId, feedData2, i19, i26, s0Var2, j5Var2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return this.f97000a == q0Var.f97000a && this.f97001b == q0Var.f97001b && kotlin.jvm.internal.o.b(this.f97002c, q0Var.f97002c) && kotlin.jvm.internal.o.b(this.f97003d, q0Var.f97003d) && this.f97004e == q0Var.f97004e && this.f97005f == q0Var.f97005f && kotlin.jvm.internal.o.b(this.f97006g, q0Var.f97006g) && kotlin.jvm.internal.o.b(this.f97007h, q0Var.f97007h);
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.f97000a) * 31) + Long.hashCode(this.f97001b)) * 31) + this.f97002c.hashCode()) * 31;
        FeedData feedData = this.f97003d;
        int iHashCode2 = (((((iHashCode + (feedData == null ? 0 : feedData.hashCode())) * 31) + Integer.hashCode(this.f97004e)) * 31) + Integer.hashCode(this.f97005f)) * 31;
        c75.s0 s0Var = this.f97006g;
        int iHashCode3 = (iHashCode2 + (s0Var == null ? 0 : s0Var.hashCode())) * 31;
        sf2.j5 j5Var = this.f97007h;
        return iHashCode3 + (j5Var != null ? j5Var.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("isValid=");
        sb6.append(this.f97000a);
        sb6.append(" feedType=");
        sb6.append(this.f97004e);
        sb6.append(" feedPosition=");
        sb6.append(this.f97005f);
        sb6.append(" feedId=");
        sb6.append(ah0.v.t(this.f97001b));
        sb6.append(" mediaId=");
        sb6.append(this.f97002c);
        sb6.append(" holder=");
        sb6.append(this.f97006g != null);
        sb6.append(" centerList=");
        sb6.append(this.f97008i.size());
        sb6.append(" feed=");
        sb6.append(this.f97003d == null);
        return sb6.toString();
    }

    public /* synthetic */ q0(boolean z16, long j16, String str, FeedData feedData, int i16, int i17, c75.s0 s0Var, sf2.j5 j5Var, int i18, kotlin.jvm.internal.i iVar) {
        this((i18 & 1) != 0 ? true : z16, (i18 & 2) != 0 ? 0L : j16, (i18 & 4) != 0 ? "" : str, (i18 & 8) != 0 ? null : feedData, (i18 & 16) != 0 ? 0 : i16, (i18 & 32) == 0 ? i17 : 0, (i18 & 64) != 0 ? null : s0Var, (i18 & 128) == 0 ? j5Var : null);
    }
}
