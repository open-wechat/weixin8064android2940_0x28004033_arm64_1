package tm1;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import wq4.s20;

/* loaded from: classes13.dex */
public class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ cm1.j f365816d;

    /* renamed from: e */
    public final /* synthetic */ l f365817e;

    public k(l lVar, cm1.j jVar) {
        this.f365817e = lVar;
        this.f365816d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/view/CardBaseCodeViewController$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        cm1.j jVar = this.f365816d;
        boolean zW0 = jVar.w0();
        l lVar = this.f365817e;
        if (zW0) {
            um1.d.g(lVar.f365824a.f365787b, 0, null, false, jVar);
        } else {
            s20 s20Var = jVar.x0().Z;
            if (s20Var != null && !x8.K0(s20Var.f409531q) && !x8.K0(s20Var.f409530p)) {
                um1.d.e(jVar.g(), s20Var, lVar.f365825b.getIntent() != null ? lVar.f365825b.getIntent().getIntExtra("key_from_scene", 3) : 3, lVar.f365825b.getIntent() != null ? lVar.f365825b.getIntent().getIntExtra("key_from_appbrand_type", 0) : 0);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11941, 20, jVar.g(), jVar.f(), "", s20Var.f409521d);
            } else if (s20Var != null && !TextUtils.isEmpty(s20Var.f409524g)) {
                um1.d.j(lVar.f365824a.f365787b, um1.a0.k(s20Var.f409524g, s20Var.f409525h), 1);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11941, 9, jVar.g(), jVar.f(), "", s20Var.f409521d);
                if (um1.a0.C(s20Var, jVar.g())) {
                    um1.a0.L(jVar.g(), s20Var.f409521d);
                    um1.d.h(lVar.f365824a.f365787b, jVar.x0().f397568m);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/view/CardBaseCodeViewController$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
