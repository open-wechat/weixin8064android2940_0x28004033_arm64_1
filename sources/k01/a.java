package k01;

import com.tencent.mm.plugin.account.ui.w5;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final w5 f285331a;

    /* renamed from: b, reason: collision with root package name */
    public final String f285332b;

    /* renamed from: c, reason: collision with root package name */
    public final String f285333c;

    /* renamed from: d, reason: collision with root package name */
    public final String f285334d;

    /* renamed from: e, reason: collision with root package name */
    public final String f285335e;

    public a(w5 loginData, String str, String str2, String str3, String str4) {
        o.g(loginData, "loginData");
        this.f285331a = loginData;
        this.f285332b = str;
        this.f285333c = str2;
        this.f285334d = str3;
        this.f285335e = str4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f285331a, aVar.f285331a) && o.b(this.f285332b, aVar.f285332b) && o.b(this.f285333c, aVar.f285333c) && o.b(this.f285334d, aVar.f285334d) && o.b(this.f285335e, aVar.f285335e);
    }

    public int hashCode() {
        int iHashCode = this.f285331a.hashCode() * 31;
        String str = this.f285332b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f285333c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f285334d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f285335e;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "AuthData(loginData=" + this.f285331a + ", authTicket=" + this.f285332b + ", authTargetUserName=" + this.f285333c + ", userSelfShowName=" + this.f285334d + ", extSpamCtxString=" + this.f285335e + ')';
    }
}
