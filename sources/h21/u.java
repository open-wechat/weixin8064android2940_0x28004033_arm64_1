package h21;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class u extends ht4.l0 {

    /* renamed from: e */
    public static final String[] f258379e = {ht4.l0.getCreateSQLs(t.f258371p, "AppBrandCommonKVData")};

    /* renamed from: d */
    public final ht4.i0 f258380d;

    public u(ht4.i0 i0Var) {
        super(i0Var, t.f258371p, "AppBrandCommonKVData", null);
        this.f258380d = i0Var;
    }

    public String G0(String str, String str2) {
        if (x8.K0(str)) {
            return str2;
        }
        t tVar = new t();
        tVar.field_key = str;
        return super.get(tVar, new String[0]) ? tVar.field_value : str2;
    }

    public boolean e(String str) {
        if (x8.K0(str)) {
            return false;
        }
        t tVar = new t();
        tVar.field_key = str;
        String strG0 = G0(str, "");
        tVar.field_value = strG0;
        return TextUtils.isEmpty(strG0) || super.delete(tVar, new String[0]);
    }

    public void x0(String str) {
        super.execSQL("AppBrandCommonKVData", String.format("delete from %s where %s like '%s%%'", "AppBrandCommonKVData", "key", str));
    }

    public boolean x2(String str, String str2) {
        if (x8.K0(str)) {
            return false;
        }
        t tVar = new t();
        tVar.field_key = str;
        tVar.field_value = str2;
        return x8.K0(str2) ? !super.delete(tVar, new String[0]) : super.replace(tVar);
    }
}
