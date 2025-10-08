package h31;

import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainerWC;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.xb;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import m31.s;
import ng.y;
import oh5.f0;

/* loaded from: classes8.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f258684d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(t tVar) {
        super(1);
        this.f258684d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MagicBrushView it = (MagicBrushView) obj;
        o.g(it, "it");
        m2.j("Luggage.WAGameJsApiInsertVideoPlayer", "InsertVideoPlayer, info: change viewType to TextureView", null);
        if (it.getViewType() != y.TextureView) {
            it.setRendererView(new s(it.getContext()));
            it.setOpaque(false);
            k6 k6VarT1 = ((l31.o) this.f258684d).T1();
            k6 k6Var = k6VarT1 instanceof k6 ? k6VarT1 : null;
            if (k6Var != null && k6Var.L1() && !k6Var.O2) {
                k6Var.O2 = true;
                xb xbVar = k6Var.f70464e;
                if (xbVar instanceof AppBrandRuntimeContainerWC) {
                    ((AppBrandRuntimeContainerWC) xbVar).W(k6Var);
                }
            }
        }
        return f0.f319900a;
    }
}
