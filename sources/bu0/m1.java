package bu0;

/* loaded from: classes7.dex */
public final class m1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f17893a;

    /* renamed from: b, reason: collision with root package name */
    public final String f17894b;

    /* renamed from: c, reason: collision with root package name */
    public final long f17895c;

    /* renamed from: d, reason: collision with root package name */
    public final long f17896d;

    /* renamed from: e, reason: collision with root package name */
    public final String f17897e;

    /* renamed from: f, reason: collision with root package name */
    public final String f17898f;

    public m1(int i16, String msgContent, long j16, long j17, String username, String str) {
        kotlin.jvm.internal.o.g(msgContent, "msgContent");
        kotlin.jvm.internal.o.g(username, "username");
        this.f17893a = i16;
        this.f17894b = msgContent;
        this.f17895c = j16;
        this.f17896d = j17;
        this.f17897e = username;
        this.f17898f = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) obj;
        return this.f17893a == m1Var.f17893a && kotlin.jvm.internal.o.b(this.f17894b, m1Var.f17894b) && this.f17895c == m1Var.f17895c && this.f17896d == m1Var.f17896d && kotlin.jvm.internal.o.b(this.f17897e, m1Var.f17897e) && kotlin.jvm.internal.o.b(this.f17898f, m1Var.f17898f);
    }

    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.f17893a) * 31) + this.f17894b.hashCode()) * 31) + Long.hashCode(this.f17895c)) * 31) + Long.hashCode(this.f17896d)) * 31) + this.f17897e.hashCode()) * 31;
        String str = this.f17898f;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ClickBizContentInfo(fromScene=" + this.f17893a + ", msgContent=" + this.f17894b + ", msgSvrId=" + this.f17895c + ", msgId=" + this.f17896d + ", username=" + this.f17897e + ", talkerUserName=" + this.f17898f + ')';
    }
}
