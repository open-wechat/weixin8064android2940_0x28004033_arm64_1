package fm2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public class d implements c75.c, r0 {

    /* renamed from: d, reason: collision with root package name */
    public a f231773d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f231774e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f231775f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f231776g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f231777h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f231778i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f231779m;

    /* renamed from: n, reason: collision with root package name */
    public int f231780n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f231781o;

    public d(a commentObj) {
        o.g(commentObj, "commentObj");
        this.f231773d = commentObj;
        x8.K0(commentObj.K0());
        this.f231776g = true;
        this.f231777h = true;
        this.f231780n = this.f231773d.E0();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return 0;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f231773d.y0();
    }

    @Override // c75.c
    public int h() {
        return this.f231773d.J0() == 0 ? 1 : 2;
    }
}
