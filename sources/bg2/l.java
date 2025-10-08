package bg2;

import wq4.i52;

/* loaded from: classes2.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final int f15548a;

    /* renamed from: b, reason: collision with root package name */
    public final i52 f15549b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f15550c;

    /* renamed from: d, reason: collision with root package name */
    public final int f15551d;

    /* renamed from: e, reason: collision with root package name */
    public final int f15552e;

    /* renamed from: f, reason: collision with root package name */
    public final int f15553f;

    /* renamed from: g, reason: collision with root package name */
    public final String f15554g;

    /* renamed from: h, reason: collision with root package name */
    public final int f15555h;

    /* renamed from: i, reason: collision with root package name */
    public final long f15556i;

    /* renamed from: j, reason: collision with root package name */
    public final String f15557j;

    /* renamed from: k, reason: collision with root package name */
    public final int f15558k;

    public l(int i16, i52 i52Var, com.tencent.mm.protobuf.g gVar, int i17, int i18, int i19, String by_pass, int i26, long j16, String str, int i27, int i28, kotlin.jvm.internal.i iVar) {
        i52Var = (i28 & 2) != 0 ? null : i52Var;
        gVar = (i28 & 4) != 0 ? null : gVar;
        by_pass = (i28 & 64) != 0 ? "" : by_pass;
        i26 = (i28 & 128) != 0 ? 0 : i26;
        j16 = (i28 & 256) != 0 ? 0L : j16;
        str = (i28 & 512) != 0 ? null : str;
        i27 = (i28 & 1024) != 0 ? -1 : i27;
        kotlin.jvm.internal.o.g(by_pass, "by_pass");
        this.f15548a = i16;
        this.f15549b = i52Var;
        this.f15550c = gVar;
        this.f15551d = i17;
        this.f15552e = i18;
        this.f15553f = i19;
        this.f15554g = by_pass;
        this.f15555h = i26;
        this.f15556i = j16;
        this.f15557j = str;
        this.f15558k = i27;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("pullType:");
        sb6.append(this.f15548a);
        sb6.append("  tabId:");
        i52 i52Var = this.f15549b;
        sb6.append(i52Var != null ? Integer.valueOf(i52Var.getInteger(0)) : null);
        sb6.append(" tabName:");
        sb6.append(i52Var != null ? i52Var.getString(1) : null);
        sb6.append(" lastBuffer:");
        sb6.append(this.f15550c);
        sb6.append(" memoryCacheFlag:");
        sb6.append(this.f15551d);
        sb6.append(" tabType:");
        sb6.append(this.f15552e);
        sb6.append(" commentScene:");
        sb6.append(this.f15553f);
        sb6.append(" subTabIndex: ");
        sb6.append(this.f15558k);
        sb6.append(" relatedObjectId:");
        sb6.append(this.f15556i);
        return sb6.toString();
    }
}
