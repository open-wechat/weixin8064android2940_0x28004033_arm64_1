package dx1;

import com.tencent.mm.sdk.platformtools.m2;
import ht4.i0;
import java.util.List;
import kw1.i;
import xu4.a0;
import ym5.l;

/* loaded from: classes8.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final i0 f216938a;

    /* renamed from: b, reason: collision with root package name */
    public final String f216939b;

    /* renamed from: c, reason: collision with root package name */
    public final List f216940c;

    public a(i0 i0Var, String str, List list) {
        this.f216938a = i0Var;
        this.f216939b = str;
        this.f216940c = list;
    }

    public boolean a() {
        boolean zI = false;
        i0 i0Var = this.f216938a;
        if (i0Var != null) {
            String str = this.f216939b;
            if (!l.e(str)) {
                String strC = c(str);
                if (l.e(strC)) {
                    return false;
                }
                String str2 = "DROP TABLE IF EXISTS " + strC;
                m2.j("EdgeComputingDataDao", "[EdgeComputingDataDao] dropTable tableName : %s", strC);
                i.b("EdgeComputingDataDao", "[EdgeComputingDataDao] dropTable tableName : %s, dropSql : %s", strC, str2);
                a0 a0Var = i0Var instanceof a0 ? (a0) i0Var : null;
                if (a0Var != null) {
                    long jN = a0Var.n();
                    try {
                        try {
                            zI = a0Var.i(strC, str2);
                        } catch (Exception e16) {
                            m2.e("EdgeComputingDataDao", "[EdgeComputingDataDao] dropTable throw Exception : " + e16.getMessage(), null);
                        }
                    } finally {
                        a0Var.h(jN);
                    }
                }
            }
        }
        return zI;
    }

    public final String b(String str) {
        if (l.e(str)) {
            return null;
        }
        return str + "_ ";
    }

    public final String c(String str) {
        if (l.e(str)) {
            return null;
        }
        return "ec_data_table_" + str;
    }
}
