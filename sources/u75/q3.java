package u75;

import android.util.Size;

/* loaded from: classes13.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f371133d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f371134e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f85.f f371135f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f371136g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(c4 c4Var, int i16, f85.f fVar, int i17) {
        super(2);
        this.f371133d = c4Var;
        this.f371134e = i16;
        this.f371135f = fVar;
        this.f371136g = i17;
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
            this.f371133d.f370893o.b(new f85.g(true, this.f371134e, this.f371135f, renderSize));
            zB = y3Var.b("Process");
        } else {
            n85.c.f309425a.e("MicroMsg.MVR.ILinkVoIPRenderLogic", "render: makeCurrent for " + this.f371136g + " error", new Object[0]);
            zB = false;
        }
        return Boolean.valueOf(zB);
    }
}
