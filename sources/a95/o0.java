package a95;

import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f1907d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1908e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i95.e f1909f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f1910g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(a1 a1Var, int i16, i95.e eVar, int i17) {
        super(2);
        this.f1907d = a1Var;
        this.f1908e = i16;
        this.f1909f = eVar;
        this.f1910g = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k95.h hVarA;
        boolean zB;
        g95.o textureRender = (g95.o) obj;
        Size renderSize = (Size) obj2;
        kotlin.jvm.internal.o.g(textureRender, "$this$textureRender");
        kotlin.jvm.internal.o.g(renderSize, "renderSize");
        w0 w0Var = (w0) textureRender;
        boolean zA = w0Var.a();
        a1 a1Var = this.f1907d;
        int i16 = this.f1910g;
        if (zA) {
            a1Var.f1825o.b(new i95.f(true, this.f1908e, this.f1909f, renderSize));
            zB = w0Var.b("Process");
            k95.g gVarB = a1Var.f1814d.f236930p.b(i16, "Process");
            hVarA = gVarB != null ? gVarB.a() : null;
            if (hVarA != null) {
                hVarA.setNeedRecreate(!zB);
            }
        } else {
            m2.e("MicroMsg.MVR.VoIPMPRenderLogic", "render: makeCurrent for " + i16 + " error", null);
            k95.g gVarB2 = a1Var.f1814d.f236930p.b(i16, "Process");
            hVarA = gVarB2 != null ? gVarB2.a() : null;
            if (hVarA != null) {
                hVarA.setNeedRecreate(true);
            }
            zB = false;
        }
        return Boolean.valueOf(zB);
    }
}
