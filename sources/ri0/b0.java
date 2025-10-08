package ri0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f346119d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f346120e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(di5.l lVar, j0 j0Var) {
        super(0);
        this.f346119d = lVar;
        this.f346120e = j0Var;
    }

    @Override // di5.a
    public Object invoke() {
        j0 j0Var = this.f346120e;
        di5.l lVar = this.f346119d;
        if (lVar != null) {
            in0.d dVar = j0Var.f346179m;
            lVar.invoke(dVar != null ? dVar.b() : null);
        }
        StringBuilder sb6 = new StringBuilder("tryCameraPreview  ");
        in0.d dVar2 = j0Var.f346179m;
        sb6.append(dVar2 != null ? dVar2.b() : null);
        m2.o("MicroMsg.LiveCoreRender", sb6.toString(), new Object[0]);
        return oh5.f0.f319900a;
    }
}
