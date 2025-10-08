package mt;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class b extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b */
    public final /* synthetic */ k f306535b;

    public b(k kVar) {
        this.f306535b = kVar;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        k kVar = this.f306535b;
        m2.j(kVar.d(), "onEnterBackground", null);
        v.V(new a(kVar));
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
    }
}
