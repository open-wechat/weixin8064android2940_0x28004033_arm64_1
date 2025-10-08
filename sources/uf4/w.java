package uf4;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.i0;
import ht4.l0;
import java.util.HashMap;
import java.util.Map;
import qb0.d0;
import rf4.k1;

/* loaded from: classes10.dex */
public class w extends l0 implements d0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f372706e = {l0.getCreateSQLs(k1.f345058J, "WalletLuckyMoney")};

    /* renamed from: f, reason: collision with root package name */
    public static final Map f372707f = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final i0 f372708d;

    public w(i0 i0Var) {
        super(i0Var, k1.f345058J, "WalletLuckyMoney", null);
        this.f372708d = i0Var;
    }

    public k1 G0(String str) {
        Cursor cursorJ = this.f372708d.j("select * from WalletLuckyMoney where mNativeUrl=?", new String[]{str});
        if (cursorJ == null) {
            return null;
        }
        if (cursorJ.getCount() == 0) {
            cursorJ.close();
            return null;
        }
        cursorJ.moveToFirst();
        k1 k1Var = new k1();
        k1Var.convertFrom(cursorJ);
        cursorJ.close();
        return k1Var;
    }

    public k1 O0(String str) {
        if (x8.K0(str)) {
            return null;
        }
        Map map = f372707f;
        if (((HashMap) map).containsKey(str)) {
            return (k1) ((HashMap) map).get(str);
        }
        k1 k1VarG0 = G0(str);
        if (k1VarG0 == null) {
            return null;
        }
        ((HashMap) map).put(str, k1VarG0);
        return k1VarG0;
    }

    @Override // ht4.l0
    /* renamed from: R0, reason: merged with bridge method [inline-methods] */
    public boolean replace(k1 k1Var) {
        if (k1Var != null) {
            Map map = f372707f;
            if (((HashMap) map).containsKey(k1Var.field_mNativeUrl)) {
                ((HashMap) map).put(k1Var.field_mNativeUrl, k1Var);
            }
        }
        return super.replace(k1Var);
    }

    public k1 x0(String str) {
        if (x8.K0(str)) {
            return null;
        }
        try {
            Cursor cursorK = this.f372708d.k("WalletLuckyMoney", new String[]{"*"}, "sendId=?", new String[]{str}, null, null, null, 2);
            try {
                if (!cursorK.moveToFirst()) {
                    cursorK.close();
                    cursorK.close();
                    return null;
                }
                k1 k1Var = new k1();
                k1Var.convertFrom(cursorK);
                cursorK.close();
                cursorK.close();
                return k1Var;
            } finally {
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.WalletLuckyMoneyStg", e16, "", new Object[0]);
            return null;
        }
    }
}
