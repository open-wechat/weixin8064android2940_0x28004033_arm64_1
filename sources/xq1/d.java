package xq1;

import com.tencent.mm.sdk.platformtools.m2;
import gl.t1;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public final class d extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f426904e;

    /* renamed from: d, reason: collision with root package name */
    public final i0 f426905d;

    static {
        String createSQLs = l0.getCreateSQLs(e.f426906v, "CgiReportLocalItemDataCache");
        kotlin.jvm.internal.o.f(createSQLs, "getCreateSQLs(...)");
        f426904e = new String[]{createSQLs};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i0 db6) {
        super(db6, e.f426906v, "CgiReportLocalItemDataCache", t1.f252567m);
        kotlin.jvm.internal.o.g(db6, "db");
        e0 e0Var = e.f426906v;
        this.f426905d = db6;
    }

    public final boolean G0(long j16) {
        int iDelete;
        try {
            iDelete = this.f426905d.delete("CgiReportLocalItemDataCache", "localItemReportId=?", new String[]{"" + j16});
        } catch (Exception e16) {
            m2.e("MicroMsg.CgiLocalDataStorage", "cur localId = " + j16 + ", delete err info = " + e16, null);
            iDelete = 0;
        }
        return iDelete > 0;
    }

    public final int x0(List list) {
        int i16 = 0;
        if (list.isEmpty()) {
            return 0;
        }
        i0 i0Var = this.f426905d;
        if (i0Var instanceof xu4.a0) {
            long jN = ((xu4.a0) i0Var).n();
            try {
                try {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (G0(((Number) it.next()).longValue())) {
                            i16++;
                        }
                    }
                } catch (Exception e16) {
                    m2.e("MicroMsg.CgiLocalDataStorage", "deleteByLocalId err info = " + e16, null);
                }
            } finally {
                i0Var.h(jN);
            }
        }
        return i16;
    }
}
