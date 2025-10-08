package u75;

import android.util.Size;

/* loaded from: classes13.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f370844d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f370845e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Size f370846f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(c4 c4Var, int i16, Size size) {
        super(2);
        this.f370844d = c4Var;
        this.f370845e = i16;
        this.f370846f = size;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Integer num;
        d85.l textureRender = (d85.l) obj;
        Size renderSize = (Size) obj2;
        kotlin.jvm.internal.o.g(textureRender, "$this$textureRender");
        kotlin.jvm.internal.o.g(renderSize, "renderSize");
        c4 c4Var = this.f370844d;
        f85.j jVar = (f85.j) c4Var.f370896r.getValue();
        int i16 = this.f370845e;
        Size size = this.f370846f;
        int iIntValue = (jVar == null || (num = (Integer) jVar.b(new f85.g(true, i16, new f85.f(size.getWidth(), size.getHeight(), 0, false, false, 24, null), new Size(size.getWidth(), size.getHeight())))) == null) ? i16 : num.intValue();
        y3 y3Var = (y3) textureRender;
        boolean zB = false;
        if (y3Var.a()) {
            c4Var.f370894p.b(new f85.g(iIntValue == i16, iIntValue, new f85.f(size.getWidth(), size.getHeight(), 0, false, false, 24, null), renderSize));
            zB = y3Var.b("HWDecode");
        } else {
            n85.c.f309425a.e("MicroMsg.MVR.ILinkVoIPRenderLogic", "hw decode: make current error", new Object[0]);
        }
        return Boolean.valueOf(zB);
    }
}
