package wd2;

import nt0.kc;

/* loaded from: classes.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f390935d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(x3 x3Var) {
        super(0);
        this.f390935d = x3Var;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f390935d.getIntent().getStringExtra("KEY_FINDER_LIVE_NOTICE_CREATE_SESSION_ID");
        if (stringExtra == null || stringExtra.length() == 0) {
            stringExtra = String.valueOf(kc.c());
        }
        return stringExtra == null ? "" : stringExtra;
    }
}
