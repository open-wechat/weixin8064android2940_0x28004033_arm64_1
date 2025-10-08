package x52;

/* loaded from: classes6.dex */
public final class ii extends r32.a {

    /* renamed from: t, reason: collision with root package name */
    public int f420283t;

    public ii() {
        super(0, "TRTC\u753b\u9762\u6e32\u67d3\u4f18\u5316\u5f00\u5173 - \u91cd\u542f\u751f\u6548", null);
        this.f420283t = -1;
    }

    @Override // o32.g
    public Object p() {
        if (this.f420283t == -1) {
            this.f420283t = ((Number) super.p()).intValue();
        }
        return Integer.valueOf(this.f420283t);
    }
}
