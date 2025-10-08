package x52;

/* loaded from: classes6.dex */
public final class h0 extends r32.a {

    /* renamed from: t, reason: collision with root package name */
    public int f420242t;

    public h0() {
        super(1, "\u76f4\u64ad\u95f4SurfaceView\u5207\u6362", null);
        this.f420242t = -1;
    }

    @Override // o32.g
    public Object p() {
        if (this.f420242t == -1) {
            this.f420242t = ((Number) super.p()).intValue() != 1 ? 0 : 1;
        }
        return Integer.valueOf(this.f420242t);
    }
}
