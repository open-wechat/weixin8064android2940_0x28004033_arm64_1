package com.tencent.mm.ui.chatting.component;

/* loaded from: classes14.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final long f187963a;

    /* renamed from: b, reason: collision with root package name */
    public final long f187964b;

    /* renamed from: c, reason: collision with root package name */
    public final int f187965c;

    /* renamed from: d, reason: collision with root package name */
    public final String f187966d;

    /* renamed from: e, reason: collision with root package name */
    public final String f187967e;

    /* renamed from: f, reason: collision with root package name */
    public final String f187968f;

    /* renamed from: g, reason: collision with root package name */
    public final String f187969g;

    /* renamed from: h, reason: collision with root package name */
    public final int f187970h;

    /* renamed from: i, reason: collision with root package name */
    public long f187971i;

    /* renamed from: j, reason: collision with root package name */
    public long f187972j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f187973k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f187974l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f187975m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f187976n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f187977o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f187978p;

    /* renamed from: q, reason: collision with root package name */
    public String f187979q;

    public q(long j16, long j17, int i16, String wxaMsgSenderUsername, String appId, String username, String enterPath, int i17) {
        kotlin.jvm.internal.o.g(wxaMsgSenderUsername, "wxaMsgSenderUsername");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(enterPath, "enterPath");
        this.f187963a = j16;
        this.f187964b = j17;
        this.f187965c = i16;
        this.f187966d = wxaMsgSenderUsername;
        this.f187967e = appId;
        this.f187968f = username;
        this.f187969g = enterPath;
        this.f187970h = i17;
        this.f187972j = -1L;
        this.f187979q = "";
    }

    public final long a() {
        if (0 < this.f187972j) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f187971i += jCurrentTimeMillis - this.f187972j;
            this.f187972j = jCurrentTimeMillis;
        }
        return this.f187971i;
    }

    public final void b(Long l16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxaReportComponent", "markEndExpose, msgId: " + this.f187963a, null);
        if (!this.f187975m) {
            if (0 < this.f187972j) {
                this.f187971i += (l16 != null ? l16.longValue() : System.currentTimeMillis()) - this.f187972j;
                this.f187972j = -1L;
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxaReportComponent", "markEndExpose, already revoked or has not exposed", null);
    }

    public final void c(Long l16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxaReportComponent", "markStartExpose, msgId: " + this.f187963a, null);
        if (!this.f187975m) {
            if (!(0 < this.f187972j)) {
                this.f187972j = l16 != null ? l16.longValue() : System.currentTimeMillis();
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxaReportComponent", "markStartExpose, already revoked or exposed", null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f187963a == qVar.f187963a && this.f187964b == qVar.f187964b && this.f187965c == qVar.f187965c && kotlin.jvm.internal.o.b(this.f187966d, qVar.f187966d) && kotlin.jvm.internal.o.b(this.f187967e, qVar.f187967e) && kotlin.jvm.internal.o.b(this.f187968f, qVar.f187968f) && kotlin.jvm.internal.o.b(this.f187969g, qVar.f187969g) && this.f187970h == qVar.f187970h;
    }

    public int hashCode() {
        return (((((((((((((Long.hashCode(this.f187963a) * 31) + Long.hashCode(this.f187964b)) * 31) + Integer.hashCode(this.f187965c)) * 31) + this.f187966d.hashCode()) * 31) + this.f187967e.hashCode()) * 31) + this.f187968f.hashCode()) * 31) + this.f187969g.hashCode()) * 31) + Integer.hashCode(this.f187970h);
    }

    public String toString() {
        return "AppMsgWxaStatInfo(msgId=" + this.f187963a + ", wxaMsgId=" + this.f187964b + ", wxaMsgType=" + this.f187965c + ", wxaMsgSenderUsername='" + this.f187966d + "', appId='" + this.f187967e + "', username='" + this.f187968f + "', enterPath='" + this.f187969g + "', scene=" + this.f187970h + ", exposeTimePeriod=" + a() + ')';
    }
}
