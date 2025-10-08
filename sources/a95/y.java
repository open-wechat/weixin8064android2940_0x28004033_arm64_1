package a95;

import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class y extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f1970d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1971e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Size f1972f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(a1 a1Var, int i16, Size size) {
        super(2);
        this.f1970d = a1Var;
        this.f1971e = i16;
        this.f1972f = size;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Integer num;
        g95.o textureRender = (g95.o) obj;
        Size renderSize = (Size) obj2;
        kotlin.jvm.internal.o.g(textureRender, "$this$textureRender");
        kotlin.jvm.internal.o.g(renderSize, "renderSize");
        a1 a1Var = this.f1970d;
        i95.i iVar = (i95.i) a1Var.f1828r.getValue();
        int i16 = this.f1971e;
        Size size = this.f1972f;
        int iIntValue = (iVar == null || (num = (Integer) iVar.b(new i95.f(true, i16, new i95.e(size.getWidth(), size.getHeight(), 0, false, false, 24, null), new Size(size.getWidth(), size.getHeight())))) == null) ? i16 : num.intValue();
        w0 w0Var = (w0) textureRender;
        boolean zB = false;
        if (w0Var.a()) {
            a1Var.f1826p.b(new i95.f(iIntValue == i16, iIntValue, new i95.e(size.getWidth(), size.getHeight(), 0, false, false, 24, null), renderSize));
            zB = w0Var.b("HWDecode");
            k95.g gVarB = a1Var.f1814d.f236930p.b(iIntValue, "HWDecode");
            k95.h hVarA = gVarB != null ? gVarB.a() : null;
            if (hVarA != null) {
                hVarA.setNeedRecreate(!zB);
            }
        } else {
            m2.e("MicroMsg.MVR.VoIPMPRenderLogic", "hw decode: make current error", null);
        }
        return Boolean.valueOf(zB);
    }
}
