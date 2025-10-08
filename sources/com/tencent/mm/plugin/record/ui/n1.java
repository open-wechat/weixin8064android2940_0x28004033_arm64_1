package com.tencent.mm.plugin.record.ui;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.t4;

/* loaded from: classes3.dex */
public class n1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordMsgImageUI f146233d;

    public n1(RecordMsgImageUI recordMsgImageUI) {
        this.f146233d = recordMsgImageUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        RecordMsgImageUI recordMsgImageUI = this.f146233d;
        com.tencent.mm.plugin.fav.ui.gallery.c cVarM6 = recordMsgImageUI.M6();
        if (cVarM6 == null) {
            m2.e("MicroMsg.ShowImageUI", "onMMMenuItemSelected: dataItem is null", null);
            return;
        }
        int itemId = menuItem.getItemId();
        if (itemId != 0) {
            if (itemId == 1) {
                recordMsgImageUI.K6();
                return;
            }
            if (itemId != 2) {
                return;
            }
            String strJ = cVarM6.j();
            recordMsgImageUI.getClass();
            ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).ga(recordMsgImageUI.getContext(), strJ, new o1(recordMsgImageUI, strJ));
            return;
        }
        String strW = cVarM6.w();
        String strJ2 = cVarM6.j();
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        rz4.a aVar = new rz4.a();
        boolean z16 = x8.f182599a;
        if (strW == null) {
            strW = "";
        }
        aVar.o(strW);
        if (strJ2 == null) {
            strJ2 = "";
        }
        aVar.s(strJ2);
        aVar.r(cVarM6.m());
        ds2.b0 b0Var = (ds2.b0) bv4.n0.c(ds2.b0.class);
        AppCompatActivity context = recordMsgImageUI.getContext();
        ds2.r rVarA = ds2.r.a(1);
        rVarA.f215819d.f215830a = 9;
        ((b45.d0) b0Var).da(context, aVar, rVarA);
    }
}
