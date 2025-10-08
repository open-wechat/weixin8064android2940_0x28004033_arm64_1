package l22;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f295291d;

    /* renamed from: e, reason: collision with root package name */
    public final String f295292e;

    /* renamed from: f, reason: collision with root package name */
    public final String f295293f;

    /* renamed from: g, reason: collision with root package name */
    public final String f295294g;

    /* renamed from: h, reason: collision with root package name */
    public final int f295295h;

    /* renamed from: i, reason: collision with root package name */
    public final int f295296i;

    /* renamed from: m, reason: collision with root package name */
    public FinderJumpInfo f295297m;

    public a(String imgUrl, String name, String price, String wording, int i16, int i17) {
        o.g(imgUrl, "imgUrl");
        o.g(name, "name");
        o.g(price, "price");
        o.g(wording, "wording");
        this.f295291d = imgUrl;
        this.f295292e = name;
        this.f295293f = price;
        this.f295294g = wording;
        this.f295295h = i16;
        this.f295296i = i17;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f295292e.hashCode();
    }

    @Override // c75.c
    public int h() {
        return this.f295296i;
    }
}
