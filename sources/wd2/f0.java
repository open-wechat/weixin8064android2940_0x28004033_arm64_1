package wd2;

/* loaded from: classes.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f390866d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(x3 x3Var) {
        super(0);
        this.f390866d = x3Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f390866d.getIntent().getBooleanExtra("KEY_FINDER_LIVE_NOTICE_SELECT_UNSPECIFIC_NOTICE", false));
    }
}
