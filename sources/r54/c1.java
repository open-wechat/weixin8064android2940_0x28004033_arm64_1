package r54;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.service.p3;
import java.util.ArrayList;
import pp2.f5;
import pp2.l8;
import wq4.kw5;

/* loaded from: classes4.dex */
public final class c1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b64.f f342477d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f342478e;

    public c1(b64.f fVar, e1 e1Var) {
        this.f342477d = fVar;
        this.f342478e = e1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic$update$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        kw5 kw5Var = new kw5();
        b64.f fVar = this.f342477d;
        kw5Var.set(5, fVar.field_PoiID);
        kw5Var.set(0, Float.valueOf((float) fVar.field_Longitude));
        kw5Var.set(1, Float.valueOf((float) fVar.field_Latitude));
        kw5Var.set(3, fVar.field_PoiName);
        ((f5) bv4.n0.c(f5.class)).getClass();
        p3 p3Var = p3.f118731a;
        e1 e1Var = this.f342478e;
        p3Var.b(e1Var.s(), kw5Var, l8.f329501e, 14, "", new b1(kw5Var, intent, e1Var));
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic$update$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
