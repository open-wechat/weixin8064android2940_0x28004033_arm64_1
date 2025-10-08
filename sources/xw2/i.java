package xw2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import kotlin.jvm.internal.o;
import wq4.k06;

/* loaded from: classes9.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f427966a = new i();

    public final r4 a() {
        int iM = qy1.d.g().m();
        if (iM == 0) {
            return null;
        }
        return r4.H(iM + "_FinderReportInfoMap");
    }

    public final k06 b(String processName) {
        byte[] bArrJ;
        o.g(processName, "processName");
        try {
            r4 r4VarA = a();
            if (r4VarA != null && (bArrJ = r4VarA.j(processName.concat("_finderReportStartActivityKey"))) != null) {
                k06 k06Var = new k06();
                k06Var.parseFrom(bArrJ);
                return k06Var;
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.FinderReportUtils", "getStartActivityInfo err " + e16.getMessage(), null);
        }
        return null;
    }

    public final void c(String processName) {
        o.g(processName, "processName");
        try {
            r4 r4VarA = a();
            if (r4VarA != null) {
                r4VarA.remove(processName.concat("_finderReportStartActivityKey"));
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.FinderReportUtils", "resetStartActivityInfo err " + e16.getMessage(), null);
        }
    }
}
