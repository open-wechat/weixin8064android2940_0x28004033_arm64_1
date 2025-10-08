package qz0;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.account.bind.ui.BindMContactUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class r1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindMContactUI f341120d;

    public r1(BindMContactUI bindMContactUI) {
        this.f341120d = bindMContactUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindMContactUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        BindMContactUI bindMContactUI = this.f341120d;
        intent.putExtra("country_name", bindMContactUI.f68763p);
        intent.putExtra("couttry_code", bindMContactUI.f68764q);
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.l(intent, bindMContactUI, 100);
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindMContactUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
