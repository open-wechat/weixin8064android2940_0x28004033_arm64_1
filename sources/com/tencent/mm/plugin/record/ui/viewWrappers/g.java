package com.tencent.mm.plugin.record.ui.viewWrappers;

import android.content.Intent;
import android.view.MenuItem;
import bv4.n0;
import n70.b0;
import nt0.k2;
import tw4.t4;
import vz1.o1;

/* loaded from: classes13.dex */
public class g implements t4 {

    /* renamed from: d */
    public final /* synthetic */ i f146292d;

    public g(i iVar) {
        this.f146292d = iVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        i iVar = this.f146292d;
        if (itemId == 1) {
            Intent intent = new Intent();
            intent.putExtra("Ksnsupload_type", 0);
            intent.putExtra("sns_kemdia_path", iVar.f146298h);
            String strA = k2.a("fav_");
            k2.d().c(strA, true).i("prePublishId", "fav_");
            intent.putExtra("reportSessionId", strA);
            oq4.l.j(iVar.f146294d, "sns", ".ui.SnsUploadUI", intent, null);
            return;
        }
        if (itemId == 2) {
            o1.A0(iVar.f146298h, iVar.f146294d, iVar.f146295e.f345980a.f416086h2);
        } else {
            if (itemId != 3) {
                return;
            }
            ((m70.g) ((b0) n0.c(b0.class))).aa(iVar.f146294d, iVar.f146298h, new f(this));
        }
    }
}
