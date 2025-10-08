package wm2;

/* loaded from: classes2.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ x0 f393650d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(x0 x0Var) {
        super(0);
        this.f393650d = x0Var;
    }

    @Override // di5.a
    public Object invoke() {
        long longExtra = this.f393650d.f393657d.getIntent().getLongExtra("key_ref_feed_id", 0L);
        if (longExtra != 0) {
            return cl2.k.f24702a.h(longExtra);
        }
        return null;
    }
}
