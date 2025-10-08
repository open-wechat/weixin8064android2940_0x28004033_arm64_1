package an3;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;

/* loaded from: classes5.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final WXMediaMessage f4706a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4707b;

    public o0(WXMediaMessage wXMediaMessage, String str) {
        this.f4706a = wXMediaMessage;
        this.f4707b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return kotlin.jvm.internal.o.b(this.f4706a, o0Var.f4706a) && kotlin.jvm.internal.o.b(this.f4707b, o0Var.f4707b);
    }

    public int hashCode() {
        WXMediaMessage wXMediaMessage = this.f4706a;
        int iHashCode = (wXMediaMessage == null ? 0 : wXMediaMessage.hashCode()) * 31;
        String str = this.f4707b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ScanBoxShareInfo(appMsg=" + this.f4706a + ", imageUrl=" + this.f4707b + ')';
    }
}
