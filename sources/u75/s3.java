package u75;

import android.util.Size;

/* loaded from: classes13.dex */
public final class s3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f371167d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f371168e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f85.f f371169f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f371170g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(c4 c4Var, int i16, f85.f fVar, int i17) {
        super(2);
        this.f371167d = c4Var;
        this.f371168e = i16;
        this.f371169f = fVar;
        this.f371170g = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zB;
        d85.l textureRender = (d85.l) obj;
        Size renderSize = (Size) obj2;
        kotlin.jvm.internal.o.g(textureRender, "$this$textureRender");
        kotlin.jvm.internal.o.g(renderSize, "renderSize");
        y3 y3Var = (y3) textureRender;
        if (y3Var.a()) {
            ((f85.j) this.f371167d.f370895q.getValue()).b(new f85.g(true, this.f371168e, this.f371169f, renderSize));
            zB = y3Var.b("Camera");
        } else {
            n85.c.f309425a.e("MicroMsg.MVR.ILinkVoIPRenderLogic", "render: makeCurrent for " + this.f371170g + " error", new Object[0]);
            zB = false;
        }
        return Boolean.valueOf(zB);
    }
}
