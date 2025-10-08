package j42;

import android.text.TextUtils;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.q04;

/* loaded from: classes11.dex */
public abstract class j0 {
    public static final byte[] a(q04 q04Var, int i16) {
        byte[] bArrO2;
        long jCurrentTimeMillis;
        xc3.i iVar;
        xc3.h hVar;
        String str;
        kotlin.jvm.internal.o.g(q04Var, "<this>");
        try {
            jCurrentTimeMillis = System.currentTimeMillis();
            if (q04Var.getInteger(2) == 4) {
                String string = !x8.K0(q04Var.getString(16)) ? q04Var.getString(16) : !x8.K0(q04Var.getString(41)) ? q04Var.getString(41) : q04Var.getString(25);
                hVar = new xc3.h(string, null, string);
                iVar = new xc3.i(q04Var.getString(0), q04Var.getInteger(3), q04Var.getString(48), i16);
            } else if (q04Var.getInteger(2) == 2) {
                hVar = new xc3.h(q04Var.getString(0), null, q04Var.getString(48));
                iVar = null;
            } else {
                iVar = null;
                hVar = null;
            }
            bArrO2 = xc3.r.INSTANCE.O2(hVar, iVar);
        } catch (Throwable th6) {
            th = th6;
            bArrO2 = null;
        }
        try {
            StringBuilder sb6 = new StringBuilder("calculateSecClientMediaFeature time:");
            sb6.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb6.append(" size:");
            sb6.append(bArrO2 != null ? Integer.valueOf(bArrO2.length) : null);
            sb6.append(" type:");
            sb6.append(q04Var.getInteger(2));
            sb6.append(" duration:");
            sb6.append(iVar != null ? Integer.valueOf(iVar.f422346b) : null);
            sb6.append(" url:");
            String str2 = "";
            if (iVar != null) {
                str = iVar.f422345a;
                if (TextUtils.isEmpty(str)) {
                    str = "";
                }
            } else {
                str = null;
            }
            sb6.append(str);
            sb6.append(" url:");
            if (hVar != null) {
                String str3 = hVar.f422343a;
                if (!TextUtils.isEmpty(str3)) {
                    str2 = str3;
                }
            } else {
                str2 = null;
            }
            sb6.append(str2);
            sb6.append(" origin:");
            sb6.append(q04Var.getString(48));
            sb6.append(" watermarkFlag:");
            sb6.append(iVar != null ? Integer.valueOf(iVar.f422348d) : null);
            m2.j("LogPost", sb6.toString(), null);
        } catch (Throwable th7) {
            th = th7;
            m2.s("LogPost", "calculateSecClientMediaFeature time e:" + th, null);
            return bArrO2;
        }
        return bArrO2;
    }

    public static final void b(FinderFeedReportObject finderFeedReportObject, String prefix) {
        kotlin.jvm.internal.o.g(finderFeedReportObject, "<this>");
        kotlin.jvm.internal.o.g(prefix, "prefix");
        m2.j("LogPost.FinderFeedReportObject", prefix + " remux:" + finderFeedReportObject.getMediaProcessCost() + ",upload:" + finderFeedReportObject.getUploadCost() + ",uploadSize:" + (finderFeedReportObject.getUploadMediaTotalSize() / 1024) + "KB,taskTotal:" + finderFeedReportObject.getPostTaskCost() + ",repost:" + finderFeedReportObject.getClickRepostCount(), null);
    }
}
