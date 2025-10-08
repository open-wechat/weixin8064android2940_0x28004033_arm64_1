package aa0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class u {

    /* renamed from: a */
    public final String f1993a;

    /* renamed from: b */
    public final long f1994b;

    /* renamed from: c */
    public final String f1995c;

    /* renamed from: d */
    public final String f1996d;

    /* renamed from: e */
    public final String f1997e;

    /* renamed from: f */
    public final String f1998f;

    /* renamed from: g */
    public final String f1999g;

    /* renamed from: h */
    public final String f2000h;

    public u(String finderUserName, long j16, String encodedUxInfo, String fromCommentScene, String enterImmerseType, String promotionRecommendInfo, String queryStr, String gameClientParams) {
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        kotlin.jvm.internal.o.g(encodedUxInfo, "encodedUxInfo");
        kotlin.jvm.internal.o.g(fromCommentScene, "fromCommentScene");
        kotlin.jvm.internal.o.g(enterImmerseType, "enterImmerseType");
        kotlin.jvm.internal.o.g(promotionRecommendInfo, "promotionRecommendInfo");
        kotlin.jvm.internal.o.g(queryStr, "queryStr");
        kotlin.jvm.internal.o.g(gameClientParams, "gameClientParams");
        this.f1993a = finderUserName;
        this.f1994b = j16;
        this.f1995c = encodedUxInfo;
        this.f1996d = fromCommentScene;
        this.f1997e = enterImmerseType;
        this.f1998f = promotionRecommendInfo;
        this.f1999g = queryStr;
        this.f2000h = gameClientParams;
    }

    public String a() {
        String str = "?finderUsername=" + this.f1993a + "&objectId=" + ah0.v.t(this.f1994b);
        String str2 = this.f1995c;
        if (str2.length() > 0) {
            str = str + "&uxinfo=" + str2;
        }
        String str3 = this.f1996d;
        if (str3.length() > 0) {
            str = str + "&commentScene=" + str3;
        }
        String str4 = this.f1997e;
        if (str4.length() > 0) {
            str = str + "&enterImmerseType=" + str4;
        }
        String str5 = this.f1998f;
        if (str5.length() > 0) {
            str = str + "&promotionRecommendInfo=" + str5;
        }
        String str6 = this.f1999g;
        if (str6.length() > 0) {
            str = str + "&query=" + str6;
        }
        String str7 = this.f2000h;
        if (str7.length() > 0) {
            str = str + "&gameClientParams=" + str7;
        }
        m2.j("FinderExtData", "result: " + str, null);
        return str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return kotlin.jvm.internal.o.b(this.f1993a, uVar.f1993a) && this.f1994b == uVar.f1994b && kotlin.jvm.internal.o.b(this.f1995c, uVar.f1995c) && kotlin.jvm.internal.o.b(this.f1996d, uVar.f1996d) && kotlin.jvm.internal.o.b(this.f1997e, uVar.f1997e) && kotlin.jvm.internal.o.b(this.f1998f, uVar.f1998f) && kotlin.jvm.internal.o.b(this.f1999g, uVar.f1999g) && kotlin.jvm.internal.o.b(this.f2000h, uVar.f2000h);
    }

    public int hashCode() {
        return (((((((((((((this.f1993a.hashCode() * 31) + Long.hashCode(this.f1994b)) * 31) + this.f1995c.hashCode()) * 31) + this.f1996d.hashCode()) * 31) + this.f1997e.hashCode()) * 31) + this.f1998f.hashCode()) * 31) + this.f1999g.hashCode()) * 31) + this.f2000h.hashCode();
    }

    public String toString() {
        return "FinderExtData(finderUserName=" + this.f1993a + ", objectId=" + this.f1994b + ", encodedUxInfo=" + this.f1995c + ", fromCommentScene=" + this.f1996d + ", enterImmerseType=" + this.f1997e + ", promotionRecommendInfo=" + this.f1998f + ", queryStr=" + this.f1999g + ", gameClientParams=" + this.f2000h + ')';
    }

    public /* synthetic */ u(String str, long j16, String str2, String str3, String str4, String str5, String str6, String str7, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? "" : str, (i16 & 2) != 0 ? 0L : j16, (i16 & 4) != 0 ? "" : str2, (i16 & 8) != 0 ? "" : str3, (i16 & 16) != 0 ? "" : str4, (i16 & 32) != 0 ? "" : str5, (i16 & 64) != 0 ? "" : str6, (i16 & 128) == 0 ? str7 : "");
    }
}
