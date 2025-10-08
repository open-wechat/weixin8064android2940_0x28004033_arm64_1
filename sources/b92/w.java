package b92;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.live.ktv.view.KTVInteractiveWidget;
import java.util.ArrayList;
import qb2.w6;
import wq4.dj1;
import wq4.jo1;

/* loaded from: classes3.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jo1 f13376d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ KTVInteractiveWidget f13377e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dj1 f13378f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f13379g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f13380h;

    public w(jo1 jo1Var, KTVInteractiveWidget kTVInteractiveWidget, dj1 dj1Var, String str, Context context) {
        this.f13376d = jo1Var;
        this.f13377e = kTVInteractiveWidget;
        this.f13378f = dj1Var;
        this.f13379g = str;
        this.f13380h = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        r82.r rVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/ktv/view/KTVInteractiveWidget$updateExposedGiftInfo$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w6 w6Var = w6.f335063a;
        z52.f fVar = z52.h.J1;
        jo1 giftInfo = this.f13376d;
        kotlin.jvm.internal.o.f(giftInfo, "$giftInfo");
        w6Var.a(fVar.b(giftInfo));
        KTVInteractiveWidget kTVInteractiveWidget = this.f13377e;
        ka2.w wVar = kTVInteractiveWidget.f105783r;
        String str = this.f13379g;
        if (wVar != null && (rVar = (r82.r) wVar.T0(r82.r.class)) != null) {
            rVar.O3(2, this.f13378f.getInteger(5), str);
        }
        if (KTVInteractiveWidget.a(kTVInteractiveWidget, this.f13380h, 1, str)) {
            KTVInteractiveWidget.b(kTVInteractiveWidget, str, 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/ktv/view/KTVInteractiveWidget$updateExposedGiftInfo$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
