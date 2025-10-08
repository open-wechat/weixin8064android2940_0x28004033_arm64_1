package q74;

import com.tencent.mm.protobuf.g;
import gf5.jx;
import gf5.kb0;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public g74.a f333582a;

    /* renamed from: b, reason: collision with root package name */
    public String f333583b;

    /* renamed from: c, reason: collision with root package name */
    public int f333584c;

    /* renamed from: d, reason: collision with root package name */
    public String f333585d;

    /* renamed from: e, reason: collision with root package name */
    public String f333586e;

    /* renamed from: f, reason: collision with root package name */
    public kb0 f333587f;

    /* renamed from: g, reason: collision with root package name */
    public jx f333588g;

    public b(g74.a bizType, String id6, int i16, String title, String coverUrl, g gVar, int i17, i iVar) {
        o.g(bizType, "bizType");
        o.g(id6, "id");
        o.g(title, "title");
        o.g(coverUrl, "coverUrl");
        this.f333582a = bizType;
        this.f333583b = id6;
        this.f333584c = i16;
        this.f333585d = title;
        this.f333586e = coverUrl;
    }

    public final boolean a(b bVar) {
        return o.b(this.f333583b, bVar != null ? bVar.f333583b : null);
    }

    public String toString() {
        return "TingFloatBallViewInfo [bizType: " + this.f333582a + ", title: " + this.f333585d + ", status: " + this.f333584c + ", id: " + this.f333583b + ']';
    }
}
