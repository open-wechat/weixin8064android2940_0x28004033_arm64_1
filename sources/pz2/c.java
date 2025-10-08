package pz2;

import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f331922d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(j jVar) {
        super(0);
        this.f331922d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f331922d.getIntent().getBooleanExtra("key_canSelectOpenIM", false));
    }
}
