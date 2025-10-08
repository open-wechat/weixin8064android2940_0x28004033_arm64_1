package oz2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelUI;
import tw4.b7;

/* loaded from: classes.dex */
public class z3 implements tz2.z {

    /* renamed from: a */
    public final /* synthetic */ ContactLabelUI f323492a;

    public z3(ContactLabelUI contactLabelUI) {
        this.f323492a = contactLabelUI;
    }

    @Override // tz2.z
    public void a(b7 b7Var) throws Resources.NotFoundException {
        ContactLabelUI contactLabelUI = this.f323492a;
        String string = contactLabelUI.getResources().getString(R.string.g9h);
        String string2 = this.f323492a.getResources().getString(R.string.g9d);
        int i16 = ContactLabelUI.M;
        com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3(contactLabelUI);
        contactLabelUI.f134811g = z3Var;
        z3Var.f197543b = contactLabelUI;
        contactLabelUI.f134811g.e();
        tw4.f3 f3Var = new tw4.f3(contactLabelUI, false);
        contactLabelUI.f134810f = f3Var;
        f3Var.y(48);
        contactLabelUI.f134810f.l(new a4(contactLabelUI));
        tw4.f3 f3Var2 = contactLabelUI.f134810f;
        f3Var2.L.setText(string);
        f3Var2.M.setHint(string2);
        f3Var2.N.setOnClickListener(new tw4.c3(f3Var2, new b4(contactLabelUI)));
        contactLabelUI.f134810f.A();
        contactLabelUI.f134810f.M.postDelayed(new c4(contactLabelUI), 100L);
    }
}
