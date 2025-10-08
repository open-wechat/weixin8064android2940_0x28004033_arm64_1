package wm2;

/* loaded from: classes2.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ x0 f393639d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(x0 x0Var) {
        super(0);
        this.f393639d = x0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f393639d.f393657d.getIntent().getIntExtra("KEY_FINDER_POST_TO_COMMENT_CHECK_STATUS", 1));
    }
}
