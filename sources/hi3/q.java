package hi3;

/* loaded from: classes6.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final long f261971a;

    /* renamed from: b, reason: collision with root package name */
    public final String f261972b;

    /* renamed from: c, reason: collision with root package name */
    public final m f261973c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f261974d;

    public q(long j16, String name, m followContext, boolean z16) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(followContext, "followContext");
        this.f261971a = j16;
        this.f261972b = name;
        this.f261973c = followContext;
        this.f261974d = z16;
    }

    public String toString() {
        return "ShootComposingTemplateTabItem(tabId=" + this.f261971a + ", name='" + this.f261972b + "', followContext=" + this.f261973c.f261953a + ", isFavorite=" + this.f261974d + ')';
    }
}
