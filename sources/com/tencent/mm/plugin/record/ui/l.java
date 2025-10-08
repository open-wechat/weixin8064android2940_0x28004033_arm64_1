package com.tencent.mm.plugin.record.ui;

import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.c3;
import com.tencent.mm.plugin.fav.ui.v3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;
import tw4.t4;
import vz1.g4;

/* loaded from: classes7.dex */
public class l implements t4 {

    /* renamed from: d */
    public final /* synthetic */ m f146220d;

    public l(m mVar) {
        this.f146220d = mVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws NoSuchAlgorithmException, ClassNotFoundException {
        int i17;
        int itemId = menuItem.getItemId();
        m mVar = this.f146220d;
        if (itemId == 0) {
            long jI = ho.c.i();
            if (mVar.f146226d.f146042y.field_type == 18) {
                jI = ho.c.h();
                i17 = R.string.c_t;
            } else {
                i17 = R.string.c_u;
            }
            FavRecordDetailUI favRecordDetailUI = mVar.f146226d;
            vz1.d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(favRecordDetailUI.f146042y.field_localId);
            long j16 = d2VarV != null ? d2VarV.field_datatotalsize : 0L;
            m2.j("MicroMsg.FavRecordDetailUI", "checkIfOverTotalSizeLimit, totalSize:%s", Long.valueOf(j16));
            if (j16 > jI) {
                tw4.e1.S(favRecordDetailUI.getContext(), favRecordDetailUI.getString(i17, x8.e0(jI)));
                return;
            }
            ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
            cn.a aVarA = c3.f94974a.a(favRecordDetailUI.f146042y, 301);
            ds2.b0 b0Var = (ds2.b0) bv4.n0.c(ds2.b0.class);
            ds2.r rVarA = ds2.r.a(4097);
            rVarA.f215819d.f215830a = 6;
            ((b45.d0) b0Var).da(favRecordDetailUI, aVarA, rVarA);
            vz1.f2.d(favRecordDetailUI.f146042y.field_localId, 1, 0, -1);
            favRecordDetailUI.L6(3);
            return;
        }
        if (itemId == 2) {
            AppCompatActivity context = mVar.f146226d.getContext();
            FavRecordDetailUI favRecordDetailUI2 = mVar.f146226d;
            tw4.e1.t(context, favRecordDetailUI2.getString(R.string.t2), "", new k(this), null);
            int i18 = FavRecordDetailUI.D;
            favRecordDetailUI2.L6(6);
            return;
        }
        if (itemId == 3) {
            Intent intent = new Intent();
            intent.putExtra("key_fav_scene", 2);
            intent.putExtra("key_fav_item_id", mVar.f146226d.f146040w);
            FavRecordDetailUI favRecordDetailUI3 = mVar.f146226d;
            vz1.o1.C0(favRecordDetailUI3.getContext(), ".ui.FavTagEditUI", intent, null);
            favRecordDetailUI3.L6(7);
            return;
        }
        if (itemId == 4) {
            Intent intent2 = new Intent();
            intent2.putExtra("key_fav_scene", 1);
            intent2.putExtra("key_fav_item_id", mVar.f146226d.f146042y.field_localId);
            vz1.o1.C0(mVar.f146226d.getContext(), ".ui.FavTagEditUI", intent2, null);
            return;
        }
        if (itemId != 5) {
            return;
        }
        FavRecordDetailUI favRecordDetailUI4 = mVar.f146226d;
        v3.b(favRecordDetailUI4, favRecordDetailUI4.f146040w, favRecordDetailUI4.f95016h);
        mVar.f146226d.L6(5);
    }
}
