package uf4;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.i0;
import ht4.l0;
import rf4.m1;

/* loaded from: classes4.dex */
public class x extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f372709e = {l0.getCreateSQLs(m1.D, "WalletPrefInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f372710d;

    public x(i0 i0Var) {
        super(i0Var, m1.D, "WalletPrefInfo", null);
        this.f372710d = i0Var;
    }

    public m1 G0(String str) {
        m1 m1Var = null;
        if (!x8.K0(str)) {
            Cursor cursorA = this.f372710d.a("select * from WalletPrefInfo where pref_key=?", new String[]{str}, 2);
            if (cursorA == null) {
                return null;
            }
            if (cursorA.moveToFirst()) {
                m1Var = new m1();
                m1Var.convertFrom(cursorA);
            }
            cursorA.close();
        }
        return m1Var;
    }

    public boolean x0(String str) {
        if (x8.K0(str)) {
            return false;
        }
        return this.f372710d.i("WalletPrefInfo", "delete from WalletPrefInfo where pref_key='" + str + "'");
    }
}
