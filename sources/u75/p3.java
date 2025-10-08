package u75;

import android.util.Size;

/* loaded from: classes13.dex */
public final class p3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f371117d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f371118e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f85.f f371119f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f371120g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(c4 c4Var, int i16, f85.f fVar, int i17) {
        super(2);
        this.f371117d = c4Var;
        this.f371118e = i16;
        this.f371119f = fVar;
        this.f371120g = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zB;
        d85.l textureRender = (d85.l) obj;
        Size renderSize = (Size) obj2;
        kotlin.jvm.internal.o.g(textureRender, "$this$textureRender");
        kotlin.jvm.internal.o.g(renderSize, "renderSize");
        y3 y3Var = (y3) textureRender;
        boolean zA = y3Var.a();
        int i16 = this.f371120g;
        if (zA) {
            this.f371117d.f370893o.b(new f85.g(true, this.f371118e, this.f371119f, renderSize));
            zB = y3Var.b("LocalRender" + i16);
        } else {
            n85.c.f309425a.e("MicroMsg.MVR.ILinkVoIPRenderLogic", "render: makeCurrent for " + i16 + " error", new Object[0]);
            zB = false;
        }
        return Boolean.valueOf(zB);
    }
}
