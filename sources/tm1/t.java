package tm1;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import wq4.s20;

/* loaded from: classes13.dex */
public class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s20 f365837d;

    /* renamed from: e */
    public final /* synthetic */ cm1.j f365838e;

    /* renamed from: f */
    public final /* synthetic */ v f365839f;

    public t(v vVar, s20 s20Var, cm1.j jVar) {
        this.f365839f = vVar;
        this.f365837d = s20Var;
        this.f365838e = jVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s20 s20Var = this.f365837d;
        boolean zK0 = x8.K0(s20Var.f409531q);
        cm1.j jVar = this.f365838e;
        v vVar = this.f365839f;
        if (!zK0 && !x8.K0(s20Var.f409530p)) {
            um1.d.e(jVar.g(), s20Var, vVar.f365825b.getIntent() != null ? vVar.f365825b.getIntent().getIntExtra("key_from_scene", 3) : 3, vVar.f365825b.getIntent() != null ? vVar.f365825b.getIntent().getIntExtra("key_from_appbrand_type", 0) : 0);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11941, 20, jVar.g(), jVar.f(), "", s20Var.f409521d);
        } else if (x8.K0(s20Var.f409524g)) {
            MMActivity mMActivity = vVar.f365825b;
            um1.r.e(mMActivity, mMActivity.getString(R.string.aw9), true);
        } else {
            um1.d.j(vVar.f365825b, um1.a0.k(s20Var.f409524g, s20Var.f409525h), 1);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[5];
            objArr[0] = 9;
            objArr[1] = jVar.g();
            objArr[2] = jVar.f();
            objArr[3] = "";
            String str = s20Var.f409521d;
            objArr[4] = str != null ? str : "";
            g0Var.c(11941, objArr);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
