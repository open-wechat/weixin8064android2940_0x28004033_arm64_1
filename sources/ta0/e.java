package ta0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class e extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b */
    public final /* synthetic */ k f362766b;

    public e(k kVar) {
        this.f362766b = kVar;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        k kVar = this.f362766b;
        m2.j(kVar.d(), "onEnterDeepBackground", null);
        ah0.v.V(new d(kVar));
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
    }
}
