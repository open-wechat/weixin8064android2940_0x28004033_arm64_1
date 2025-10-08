package mt;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class e extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b */
    public final /* synthetic */ k f306538b;

    public e(k kVar) {
        this.f306538b = kVar;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        k kVar = this.f306538b;
        m2.j(kVar.d(), "onEnterDeepBackground", null);
        v.V(new d(kVar));
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
    }
}
