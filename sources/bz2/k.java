package bz2;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.i0;
import ht4.l0;

/* loaded from: classes4.dex */
public class k extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f18739e = {l0.getCreateSQLs(i.f18737r, "IPCallPopularCountry")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f18740d;

    public k(i0 i0Var) {
        super(i0Var, i.f18737r, "IPCallPopularCountry", null);
        new j(this);
        this.f18740d = i0Var;
    }

    @Override // ht4.l0
    public String getTableName() {
        return "IPCallPopularCountry";
    }

    public void x0(int i16, long j16) {
        boolean zReplace;
        i iVar = new i();
        Cursor cursorK = this.f18740d.k("IPCallPopularCountry", null, "countryCode=?", new String[]{Integer.toString(i16)}, null, null, null, 2);
        if (cursorK.moveToFirst()) {
            iVar.convertFrom(cursorK);
            iVar.field_callTimeCount++;
            iVar.field_lastCallTime = j16;
            zReplace = super.replace(iVar);
            cursorK.close();
        } else {
            m2.j("MicroMsg.IPCallPopularCountryStorage", "get null with countryCode:" + i16, null);
            cursorK.close();
            iVar.field_countryCode = i16;
            iVar.field_lastCallTime = j16;
            iVar.field_callTimeCount = 1L;
            zReplace = insert(iVar);
        }
        m2.j("MicroMsg.IPCallPopularCountryStorage", "updatePopularCountryCode ret:" + zReplace, null);
    }
}
