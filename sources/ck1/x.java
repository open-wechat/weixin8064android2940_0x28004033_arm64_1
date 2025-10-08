package ck1;

import android.content.Intent;
import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.BrandServiceIndexUI;
import com.tencent.mm.sdk.platformtools.a3;
import tw4.t4;

/* loaded from: classes7.dex */
public class x implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BrandServiceIndexUI f24569d;

    public x(BrandServiceIndexUI brandServiceIndexUI) {
        this.f24569d = brandServiceIndexUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        int itemId = menuItem.getItemId();
        BrandServiceIndexUI brandServiceIndexUI = this.f24569d;
        if (itemId == 1) {
            int i17 = BrandServiceIndexUI.f88558p;
            brandServiceIndexUI.getClass();
            if (!com.tencent.mm.plugin.websearch.o1.g(0)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BrandService.BrandServiceIndexUI", "fts h5 template not avail", null);
                return;
            }
            ((com.tencent.mm.plugin.websearch.r1) ((mh4.b1) bv4.n0.c(mh4.b1.class))).fa(a3.f181960a, new y(brandServiceIndexUI));
            return;
        }
        if (menuItem.getItemId() == 2) {
            int i18 = BrandServiceIndexUI.f88558p;
            brandServiceIndexUI.getClass();
            Intent intent = new Intent();
            intent.putExtra("intent_service_type", brandServiceIndexUI.f88561g);
            oq4.l.j(brandServiceIndexUI, "brandservice", ".ui.userinfo.ui.BrandServiceUserInfoManageUI", intent, null);
            return;
        }
        if (menuItem.getItemId() == 3) {
            int i19 = BrandServiceIndexUI.f88558p;
            String string = brandServiceIndexUI.getContext().getResources().getString(R.string.amk);
            String string2 = brandServiceIndexUI.getContext().getResources().getString(R.string.anh);
            String string3 = brandServiceIndexUI.getContext().getResources().getString(R.string.ang);
            i90.u0 u0Var = (i90.u0) bv4.n0.c(i90.u0.class);
            z zVar = new z(brandServiceIndexUI);
            ((h90.z0) u0Var).getClass();
            yp3.k0.g(brandServiceIndexUI, string, string2, string3, zVar);
        }
    }
}
