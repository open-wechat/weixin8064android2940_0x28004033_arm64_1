package ff;

import com.tencent.luggage.xweb_ext.extendplugin.component.live.livepusher.StickerItemInfo$StickerBackType;
import com.tencent.luggage.xweb_ext.extendplugin.component.live.livepusher.StickerItemInfo$TriggerAction;

/* loaded from: classes10.dex */
public final class m1 implements k {

    /* renamed from: a, reason: collision with root package name */
    public final int f228561a;

    /* renamed from: b, reason: collision with root package name */
    public final String f228562b;

    /* renamed from: c, reason: collision with root package name */
    public final int f228563c;

    /* renamed from: d, reason: collision with root package name */
    public final StickerItemInfo$TriggerAction f228564d;

    /* renamed from: e, reason: collision with root package name */
    public final String f228565e;

    /* renamed from: f, reason: collision with root package name */
    public final String f228566f;

    /* renamed from: g, reason: collision with root package name */
    public final j1 f228567g;

    /* renamed from: h, reason: collision with root package name */
    public final StickerItemInfo$StickerBackType f228568h;

    public m1(int i16, String name, int i17, StickerItemInfo$TriggerAction triggerAction, String resPath, String resPathMd5, j1 j1Var, StickerItemInfo$StickerBackType type) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(triggerAction, "triggerAction");
        kotlin.jvm.internal.o.g(resPath, "resPath");
        kotlin.jvm.internal.o.g(resPathMd5, "resPathMd5");
        kotlin.jvm.internal.o.g(type, "type");
        this.f228561a = i16;
        this.f228562b = name;
        this.f228563c = i17;
        this.f228564d = triggerAction;
        this.f228565e = resPath;
        this.f228566f = resPathMd5;
        this.f228567g = j1Var;
        this.f228568h = type;
    }

    @Override // ff.k
    public String a() {
        return "StickerItemInfo(resPath='" + this.f228565e + "', resPathMd5='" + this.f228566f + "')";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) obj;
        return this.f228561a == m1Var.f228561a && kotlin.jvm.internal.o.b(this.f228562b, m1Var.f228562b) && this.f228563c == m1Var.f228563c && this.f228564d == m1Var.f228564d && kotlin.jvm.internal.o.b(this.f228565e, m1Var.f228565e) && kotlin.jvm.internal.o.b(this.f228566f, m1Var.f228566f) && kotlin.jvm.internal.o.b(this.f228567g, m1Var.f228567g) && this.f228568h == m1Var.f228568h;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Integer.hashCode(this.f228561a) * 31) + this.f228562b.hashCode()) * 31) + Integer.hashCode(this.f228563c)) * 31) + this.f228564d.hashCode()) * 31) + this.f228565e.hashCode()) * 31) + this.f228566f.hashCode()) * 31;
        j1 j1Var = this.f228567g;
        return ((iHashCode + (j1Var == null ? 0 : j1Var.hashCode())) * 31) + this.f228568h.hashCode();
    }

    public String toString() {
        return "StickerItemInfo(id=" + this.f228561a + ", name=" + this.f228562b + ", frameCount=" + this.f228563c + ", triggerAction=" + this.f228564d + ", resPath=" + this.f228565e + ", resPathMd5=" + this.f228566f + ", pos=" + this.f228567g + ", type=" + this.f228568h + ')';
    }
}
