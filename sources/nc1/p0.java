package nc1;

import android.view.MenuItem;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardVerifyPwdFrag;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;
import wq4.mb;

/* loaded from: classes8.dex */
public class p0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f309866d;

    public p0(q0 q0Var) {
        this.f309866d = q0Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        q0 q0Var = this.f309866d;
        mb mbVar = (mb) q0Var.f309867d.f84325e.f405549f.get(menuItem.getItemId());
        if (mbVar == null) {
            m2.e("MicroMsg.AppBrandIDCardVerifyPwdFrag", "not find phone_id, menuItem id :%d", Integer.valueOf(menuItem.getItemId()));
            return;
        }
        m2.j("MicroMsg.AppBrandIDCardVerifyPwdFrag", "select menuItem id:%d, phone_id:%s, show_phone:%s, bank_type:%s", Integer.valueOf(menuItem.getItemId()), mbVar.f404823d, mbVar.f404824e, mbVar.f404825f);
        AppBrandIDCardVerifyPwdFrag appBrandIDCardVerifyPwdFrag = q0Var.f309867d;
        appBrandIDCardVerifyPwdFrag.f84326f = mbVar;
        appBrandIDCardVerifyPwdFrag.f84331n.setText(mbVar.f404824e);
    }
}
