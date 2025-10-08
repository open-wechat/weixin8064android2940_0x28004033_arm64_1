package h62;

import ah0.b0;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import wq4.fk1;
import wq4.yw3;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final String f259275a;

    /* renamed from: b, reason: collision with root package name */
    public fk1 f259276b;

    /* renamed from: c, reason: collision with root package name */
    public FinderJumpInfo f259277c;

    public j(String id6, fk1 extInfo, FinderJumpInfo jumpInfo) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        this.f259275a = id6;
        this.f259276b = extInfo;
        this.f259277c = jumpInfo;
    }

    public final boolean a() {
        yw3 lite_app_info = this.f259277c.getLite_app_info();
        return lite_app_info != null && lite_app_info.getInteger(11) == 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.o.b(this.f259275a, jVar.f259275a) && kotlin.jvm.internal.o.b(this.f259276b, jVar.f259276b) && kotlin.jvm.internal.o.b(this.f259277c, jVar.f259277c);
    }

    public int hashCode() {
        return (((this.f259275a.hashCode() * 31) + this.f259276b.hashCode()) * 31) + this.f259277c.hashCode();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("id:");
        sb6.append(this.f259275a);
        sb6.append(',');
        sb6.append(b0.g(this.f259276b));
        sb6.append('\n');
        sb6.append(this.f259277c.getWording());
        sb6.append(",position:");
        yw3 lite_app_info = this.f259277c.getLite_app_info();
        sb6.append(lite_app_info != null ? Integer.valueOf(lite_app_info.getInteger(11)) : null);
        return sb6.toString();
    }
}
