package pk0;

import android.view.MotionEvent;
import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushClickEnumExt$ActionType;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushClickEnumExt$EventType;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushClickEnumExt$RoleType;

/* loaded from: classes8.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f327929d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f327930e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f327931f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(c0 c0Var, kotlin.jvm.internal.h0 h0Var, String str) {
        super(1);
        this.f327929d = c0Var;
        this.f327930e = h0Var;
        this.f327931f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Throwable {
        String strIa;
        MotionEvent ev5 = (MotionEvent) obj;
        kotlin.jvm.internal.o.g(ev5, "ev");
        if (((y33.i) bv4.n0.c(y33.i.class)).l7() && ev5.getAction() == 1) {
            lf0.g gVar = new lf0.g();
            x33.i iVar = (x33.i) bv4.n0.c(x33.i.class);
            c0 c0Var = this.f327929d;
            if (iVar != null) {
                strIa = ((w33.e) iVar).Ia(c0Var.f327862x.f337747a);
            } else {
                strIa = "";
            }
            kotlin.jvm.internal.h0 h0Var = this.f327930e;
            gVar.o("w", ((MagicSclViewContainer) h0Var.f292782d).getWidth());
            gVar.o("h", ((MagicSclViewContainer) h0Var.f292782d).getHeight());
            gVar.h("mb_biz_version", c0Var.f327862x.f337747a + ':' + strIa);
            y33.i iVar2 = (y33.i) bv4.n0.c(y33.i.class);
            String instanceName = c0Var.f327862x.f337747a;
            kotlin.jvm.internal.o.g(instanceName, "instanceName");
            String strO0 = wk5.n0.o0(instanceName, "-", instanceName);
            long jCurrentTimeMillis = System.currentTimeMillis();
            IMagicBrushClickEnumExt$RoleType iMagicBrushClickEnumExt$RoleType = IMagicBrushClickEnumExt$RoleType.ADClient;
            IMagicBrushClickEnumExt$EventType iMagicBrushClickEnumExt$EventType = IMagicBrushClickEnumExt$EventType.NativeClick;
            IMagicBrushClickEnumExt$ActionType iMagicBrushClickEnumExt$ActionType = IMagicBrushClickEnumExt$ActionType.NativeTriggerClick;
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            String strR = wk5.i0.r(string, ",", ";", false);
            kotlin.jvm.internal.o.d(iVar2);
            y33.i.L7(iVar2, strO0, 0, jCurrentTimeMillis, "", iMagicBrushClickEnumExt$RoleType, iMagicBrushClickEnumExt$EventType, iMagicBrushClickEnumExt$ActionType, 0, 0, strR, this.f327931f, 386, null);
        }
        return oh5.f0.f319900a;
    }
}
