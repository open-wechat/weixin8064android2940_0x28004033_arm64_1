package b45;

import com.tencent.mm.plugin.gamesharecard.LiteAppBizDataInfo;

/* loaded from: classes7.dex */
public final class h6 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f12124a = true;

    /* renamed from: b, reason: collision with root package name */
    public String f12125b = null;

    /* renamed from: c, reason: collision with root package name */
    public String f12126c = null;

    /* renamed from: d, reason: collision with root package name */
    public LiteAppBizDataInfo f12127d = null;

    /* renamed from: e, reason: collision with root package name */
    public int f12128e = 0;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h6)) {
            return false;
        }
        h6 h6Var = (h6) obj;
        return this.f12124a == h6Var.f12124a && kotlin.jvm.internal.o.b(this.f12125b, h6Var.f12125b) && kotlin.jvm.internal.o.b(this.f12126c, h6Var.f12126c) && kotlin.jvm.internal.o.b(this.f12127d, h6Var.f12127d) && this.f12128e == h6Var.f12128e;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f12124a) * 31;
        String str = this.f12125b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f12126c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LiteAppBizDataInfo liteAppBizDataInfo = this.f12127d;
        return ((iHashCode3 + (liteAppBizDataInfo != null ? liteAppBizDataInfo.hashCode() : 0)) * 31) + Integer.hashCode(this.f12128e);
    }

    public String toString() {
        return "SendWXMediaMessageExtInfo(ifSetTodo=" + this.f12124a + ", platformSignature=" + this.f12125b + ", gameShareMsgId=" + this.f12126c + ", liteAppBizDataInfo=" + this.f12127d + ", isModified=" + this.f12128e + ')';
    }
}
