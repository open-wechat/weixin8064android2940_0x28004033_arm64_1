package uf4;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.i0;
import ht4.l0;
import rf4.s1;
import wq4.ru4;

/* loaded from: classes8.dex */
public class y extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f372711e = {l0.getCreateSQLs(s1.f345123y, "WalletRegionGreyAreaList")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f372712d;

    public y(i0 i0Var) {
        super(i0Var, s1.f345123y, "WalletRegionGreyAreaList", null);
        this.f372712d = i0Var;
    }

    public void G0(int i16, ru4 ru4Var) {
        s1 s1Var = new s1();
        s1Var.field_wallet_region = i16;
        try {
            s1Var.field_wallet_grey_item_buf = ru4Var.toByteArray();
        } catch (Exception e16) {
            m2.e("MicroMsg.WalletRegionGreyItemStg", "setWalletRegionGreyItem error " + e16.getMessage(), null);
        }
        super.replace(s1Var);
    }

    public s1 x0(int i16) {
        String str = "select * from WalletRegionGreyAreaList where wallet_region = " + i16;
        Cursor cursorA = this.f372712d.a(str, null, 2);
        m2.j("MicroMsg.WalletRegionGreyItemStg", "getWalletRegionGreyItem " + str, null);
        if (cursorA == null) {
            return new s1();
        }
        s1 s1Var = new s1();
        if (cursorA.moveToNext()) {
            s1Var = new s1();
            s1Var.convertFrom(cursorA);
        }
        m2.j("MicroMsg.WalletRegionGreyItemStg", "get grey item ", null);
        cursorA.close();
        return s1Var;
    }
}
