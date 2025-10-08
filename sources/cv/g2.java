package cv;

import java.util.List;

/* loaded from: classes8.dex */
public final class g2 {

    /* renamed from: a, reason: collision with root package name */
    public final long f206221a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f206222b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f206223c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f206224d;

    /* renamed from: e, reason: collision with root package name */
    public final List f206225e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f206226f;

    /* renamed from: g, reason: collision with root package name */
    public final Long f206227g;

    /* renamed from: h, reason: collision with root package name */
    public final Long f206228h;

    /* renamed from: i, reason: collision with root package name */
    public final Integer f206229i;

    /* renamed from: j, reason: collision with root package name */
    public final String f206230j;

    public g2(long j16, Integer num, Integer num2, Integer num3, List list, Integer num4, Long l16, Long l17, Integer num5, String str) {
        this.f206221a = j16;
        this.f206222b = num;
        this.f206223c = num2;
        this.f206224d = num3;
        this.f206225e = list;
        this.f206226f = num4;
        this.f206227g = l16;
        this.f206228h = l17;
        this.f206229i = num5;
        this.f206230j = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g2)) {
            return false;
        }
        g2 g2Var = (g2) obj;
        return this.f206221a == g2Var.f206221a && kotlin.jvm.internal.o.b(this.f206222b, g2Var.f206222b) && kotlin.jvm.internal.o.b(this.f206223c, g2Var.f206223c) && kotlin.jvm.internal.o.b(this.f206224d, g2Var.f206224d) && kotlin.jvm.internal.o.b(this.f206225e, g2Var.f206225e) && kotlin.jvm.internal.o.b(this.f206226f, g2Var.f206226f) && kotlin.jvm.internal.o.b(this.f206227g, g2Var.f206227g) && kotlin.jvm.internal.o.b(this.f206228h, g2Var.f206228h) && kotlin.jvm.internal.o.b(this.f206229i, g2Var.f206229i) && kotlin.jvm.internal.o.b(this.f206230j, g2Var.f206230j);
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.f206221a) * 31;
        Integer num = this.f206222b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f206223c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f206224d;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List list = this.f206225e;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num4 = this.f206226f;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Long l16 = this.f206227g;
        int iHashCode7 = (iHashCode6 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.f206228h;
        int iHashCode8 = (iHashCode7 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Integer num5 = this.f206229i;
        int iHashCode9 = (iHashCode8 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str = this.f206230j;
        return iHashCode9 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "BizTLResortEventInfo(sessionId=" + this.f206221a + ", unreadMsgCount=" + this.f206222b + ", unExposeMsgCount=" + this.f206223c + ", unValidExposeMsgCount=" + this.f206224d + ", unreadMsgTimeStampList=" + this.f206225e + ", covBoxIndex=" + this.f206226f + ", digestMsgBizUin=" + this.f206227g + ", digestMsgId=" + this.f206228h + ", digestMsgIdx=" + this.f206229i + ", digestWording=" + this.f206230j + ')';
    }
}
