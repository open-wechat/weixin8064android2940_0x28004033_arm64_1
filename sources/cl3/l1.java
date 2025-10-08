package cl3;

/* loaded from: classes.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f24871a;

    /* renamed from: b, reason: collision with root package name */
    public final String f24872b;

    /* renamed from: c, reason: collision with root package name */
    public final String f24873c;

    /* renamed from: d, reason: collision with root package name */
    public final String f24874d;

    /* renamed from: e, reason: collision with root package name */
    public final String f24875e;

    /* renamed from: f, reason: collision with root package name */
    public final int f24876f;

    /* renamed from: g, reason: collision with root package name */
    public final String f24877g;

    /* renamed from: h, reason: collision with root package name */
    public final String f24878h;

    /* renamed from: i, reason: collision with root package name */
    public final String f24879i;

    /* renamed from: j, reason: collision with root package name */
    public final String f24880j;

    /* renamed from: k, reason: collision with root package name */
    public final String f24881k;

    public l1(String nsCountryCode, String nsPhoneNUmber, String nsFormatdPhoneNumber, String smsUpMobile, String smsUpcode, int i16, String headImgUrl, String nickName, String mobile_verify_count_down_sec, String reg_style, String switchToWxId) {
        kotlin.jvm.internal.o.g(nsCountryCode, "nsCountryCode");
        kotlin.jvm.internal.o.g(nsPhoneNUmber, "nsPhoneNUmber");
        kotlin.jvm.internal.o.g(nsFormatdPhoneNumber, "nsFormatdPhoneNumber");
        kotlin.jvm.internal.o.g(smsUpMobile, "smsUpMobile");
        kotlin.jvm.internal.o.g(smsUpcode, "smsUpcode");
        kotlin.jvm.internal.o.g(headImgUrl, "headImgUrl");
        kotlin.jvm.internal.o.g(nickName, "nickName");
        kotlin.jvm.internal.o.g(mobile_verify_count_down_sec, "mobile_verify_count_down_sec");
        kotlin.jvm.internal.o.g(reg_style, "reg_style");
        kotlin.jvm.internal.o.g(switchToWxId, "switchToWxId");
        this.f24871a = nsCountryCode;
        this.f24872b = nsPhoneNUmber;
        this.f24873c = nsFormatdPhoneNumber;
        this.f24874d = smsUpMobile;
        this.f24875e = smsUpcode;
        this.f24876f = i16;
        this.f24877g = headImgUrl;
        this.f24878h = nickName;
        this.f24879i = mobile_verify_count_down_sec;
        this.f24880j = reg_style;
        this.f24881k = switchToWxId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        return kotlin.jvm.internal.o.b(this.f24871a, l1Var.f24871a) && kotlin.jvm.internal.o.b(this.f24872b, l1Var.f24872b) && kotlin.jvm.internal.o.b(this.f24873c, l1Var.f24873c) && kotlin.jvm.internal.o.b(this.f24874d, l1Var.f24874d) && kotlin.jvm.internal.o.b(this.f24875e, l1Var.f24875e) && this.f24876f == l1Var.f24876f && kotlin.jvm.internal.o.b(this.f24877g, l1Var.f24877g) && kotlin.jvm.internal.o.b(this.f24878h, l1Var.f24878h) && kotlin.jvm.internal.o.b(this.f24879i, l1Var.f24879i) && kotlin.jvm.internal.o.b(this.f24880j, l1Var.f24880j) && kotlin.jvm.internal.o.b(this.f24881k, l1Var.f24881k);
    }

    public int hashCode() {
        return (((((((((((((((((((this.f24871a.hashCode() * 31) + this.f24872b.hashCode()) * 31) + this.f24873c.hashCode()) * 31) + this.f24874d.hashCode()) * 31) + this.f24875e.hashCode()) * 31) + Integer.hashCode(this.f24876f)) * 31) + this.f24877g.hashCode()) * 31) + this.f24878h.hashCode()) * 31) + this.f24879i.hashCode()) * 31) + this.f24880j.hashCode()) * 31) + this.f24881k.hashCode();
    }

    public String toString() {
        return "MyAccountData(nsCountryCode=" + this.f24871a + ", nsPhoneNUmber=" + this.f24872b + ", nsFormatdPhoneNumber=" + this.f24873c + ", smsUpMobile=" + this.f24874d + ", smsUpcode=" + this.f24875e + ", iRegisterControlFlag=" + this.f24876f + ", headImgUrl=" + this.f24877g + ", nickName=" + this.f24878h + ", mobile_verify_count_down_sec=" + this.f24879i + ", reg_style=" + this.f24880j + ", switchToWxId=" + this.f24881k + ')';
    }
}
