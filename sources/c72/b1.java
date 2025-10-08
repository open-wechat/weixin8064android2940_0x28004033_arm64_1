package c72;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.kc;

/* loaded from: classes13.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f19997d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f19998e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(Context context, e1 e1Var) {
        super(0);
        this.f19997d = context;
        this.f19998e = e1Var;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.f0 f0Var;
        th0.q liveCore;
        Context context = this.f19997d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.g(context.getResources().getString(R.string.efs));
        r1Var.n(context.getResources().getString(R.string.f47355d41));
        r1Var.l(a1.f19991a);
        r1Var.o();
        e1 e1Var = this.f19998e;
        kc kcVar = e1Var.f20044a.f208501e;
        com.tencent.mm.plugin.finder.live.view.t1 t1Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.t1 ? (com.tencent.mm.plugin.finder.live.view.t1) kcVar : null;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (t1Var == null || (liveCore = t1Var.getLiveCore()) == null) {
            f0Var = null;
        } else {
            th0.q.Z0(liveCore, null, false, 2, null);
            f0Var = f0Var2;
        }
        x xVar = e1Var.f20044a;
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e(e1Var.f20045b, "uploadSticker reset blend but pluginLayout:" + xVar.f208501e + " get liveCore fail!", null);
        }
        xVar.i4("uploadSticker_fail", null);
        b2 b2VarV3 = xVar.V3();
        com.tencent.mm.sdk.platformtools.m2.j(b2VarV3.f20000b, "resetTextBitmap", null);
        b2VarV3.f20005g = null;
        b2VarV3.f20006h = 1.0f;
        xVar.V3().e("uploadSticker_fail");
        ((h62.g) xVar.business(h62.g.class)).J3("uploadSticker_fail", null, false);
        return f0Var2;
    }
}
