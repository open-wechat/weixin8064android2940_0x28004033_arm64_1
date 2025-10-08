package g10;

import nt0.kc;

/* loaded from: classes7.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f234974d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar) {
        super(0);
        this.f234974d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(this.f234974d.getIntent().getLongExtra("KEY_START_TIME", kc.c()));
    }
}
