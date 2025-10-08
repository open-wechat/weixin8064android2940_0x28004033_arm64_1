package ta0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class b extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b */
    public final /* synthetic */ k f362763b;

    public b(k kVar) {
        this.f362763b = kVar;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        k kVar = this.f362763b;
        m2.j(kVar.d(), "onEnterBackground", null);
        ah0.v.V(new a(kVar));
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
    }
}
