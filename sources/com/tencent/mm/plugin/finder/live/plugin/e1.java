package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes.dex */
public final class e1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f106452a;

    /* renamed from: b, reason: collision with root package name */
    public final long f106453b;

    /* renamed from: c, reason: collision with root package name */
    public final CharSequence f106454c;

    /* renamed from: d, reason: collision with root package name */
    public final FinderJumpInfo f106455d;

    /* renamed from: e, reason: collision with root package name */
    public final CharSequence f106456e;

    /* renamed from: f, reason: collision with root package name */
    public final CharSequence f106457f;

    public e1(int i16, long j16, CharSequence title, FinderJumpInfo finderJumpInfo, CharSequence subTitle, CharSequence charSequence, int i17, kotlin.jvm.internal.i iVar) {
        finderJumpInfo = (i17 & 8) != 0 ? null : finderJumpInfo;
        subTitle = (i17 & 16) != 0 ? "" : subTitle;
        charSequence = (i17 & 32) != 0 ? null : charSequence;
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(subTitle, "subTitle");
        this.f106452a = i16;
        this.f106453b = j16;
        this.f106454c = title;
        this.f106455d = finderJumpInfo;
        this.f106456e = subTitle;
        this.f106457f = charSequence;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        return this.f106452a == e1Var.f106452a && this.f106453b == e1Var.f106453b && kotlin.jvm.internal.o.b(this.f106454c, e1Var.f106454c) && kotlin.jvm.internal.o.b(this.f106455d, e1Var.f106455d) && kotlin.jvm.internal.o.b(this.f106456e, e1Var.f106456e) && kotlin.jvm.internal.o.b(this.f106457f, e1Var.f106457f);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.f106452a) * 31) + Long.hashCode(this.f106453b)) * 31) + this.f106454c.hashCode()) * 31;
        FinderJumpInfo finderJumpInfo = this.f106455d;
        int iHashCode2 = (((iHashCode + (finderJumpInfo == null ? 0 : finderJumpInfo.hashCode())) * 31) + this.f106456e.hashCode()) * 31;
        CharSequence charSequence = this.f106457f;
        return iHashCode2 + (charSequence != null ? charSequence.hashCode() : 0);
    }

    public String toString() {
        return "CommonInfo(type=" + this.f106452a + ", value=" + this.f106453b + ", title=" + ((Object) this.f106454c) + ", jump=" + this.f106455d + ", subTitle=" + ((Object) this.f106456e) + ", valueStr=" + ((Object) this.f106457f) + ')';
    }
}
