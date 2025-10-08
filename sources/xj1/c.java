package xj1;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.common.Scopes;
import gl.b1;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import nt0.kc;
import xu4.a0;

/* loaded from: classes9.dex */
public final class c extends l0 {

    /* renamed from: e */
    public static final b f424067e = new b(null);

    /* renamed from: f */
    public static final String[] f424068f;

    /* renamed from: d */
    public final i0 f424069d;

    static {
        e0 e0Var = a.S;
        f424068f = new String[]{l0.getCreateSQLs(a.S, "BizFansContact")};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i0 db6) {
        super(db6, a.S, "BizFansContact", b1.f248351x);
        kotlin.jvm.internal.o.g(db6, "db");
        e0 e0Var = a.S;
        this.f424069d = db6;
    }

    public final boolean G0(a contact) {
        int iE;
        kotlin.jvm.internal.o.g(contact, "contact");
        String str = contact.field_openid;
        if (str == null || str.length() == 0) {
            return false;
        }
        contact.field_createTime = kc.c();
        String field_openid = contact.field_openid;
        kotlin.jvm.internal.o.f(field_openid, "field_openid");
        a aVarX0 = x0(field_openid);
        i0 i0Var = this.f424069d;
        if (aVarX0 == null) {
            iE = (int) i0Var.c("BizFansContact", Scopes.OPEN_ID, contact.convertTo());
        } else {
            ContentValues contentValuesConvertTo = contact.convertTo();
            contentValuesConvertTo.remove("rowid");
            iE = i0Var.e("BizFansContact", contentValuesConvertTo, "openid=?", new String[]{contact.field_openid});
        }
        if (iE > 0) {
            doNotify("BizFansContact", 3, contact);
        }
        return iE > 0;
    }

    public final a x0(String openid) {
        a aVar;
        kotlin.jvm.internal.o.g(openid, "openid");
        Cursor cursorA = this.f424069d.a("SELECT *, rowid FROM BizFansContact WHERE openid = " + a0.q(openid), null, 2);
        boolean z16 = false;
        if (cursorA != null) {
            try {
                if (cursorA.moveToFirst()) {
                    z16 = true;
                }
            } finally {
            }
        }
        if (z16) {
            aVar = new a();
            aVar.convertFrom(cursorA);
        } else {
            aVar = null;
        }
        ai5.b.a(cursorA, null);
        return aVar;
    }
}
