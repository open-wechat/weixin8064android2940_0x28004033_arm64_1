package urgen.ur_C563;

import bv4.n0;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kq1.a;
import lq1.v;
import ql3.f;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\n\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J \u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0007JC\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000fH\u0007\u00a2\u0006\u0004\b\u0012\u0010\u0013JC\u0010\u0016\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000fH\u0007\u00a2\u0006\u0004\b\u0016\u0010\u0013\u00a8\u0006\u0019"}, d2 = {"Lurgen/ur_C563/URS_4700;", "", "", "kvId", "", "value", "Loh5/f0;", "UR_D37D", "key", "UR_F63A", "eventId", "", "routeRule", "", "isRtReport", "", "keyArr", "valueArr", "UR_52D0", "(Ljava/lang/String;JZ[Ljava/lang/String;[Ljava/lang/String;)V", "bizId", "isBatchReport", "UR_AA7A", "<init>", "()V", "plugin-ilink_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class URS_4700 {
    public static final URS_4700 INSTANCE = new URS_4700();

    private URS_4700() {
    }

    public static final void UR_52D0(String eventId, long routeRule, boolean isRtReport, String[] keyArr, String[] valueArr) {
        o.g(eventId, "eventId");
        o.g(keyArr, "keyArr");
        o.g(valueArr, "valueArr");
        if (eventId.length() == 0) {
            return;
        }
        HashMap map = new HashMap();
        if (keyArr.length == valueArr.length) {
            int length = keyArr.length;
            for (int i16 = 0; i16 < length; i16++) {
                map.put(keyArr[i16], valueArr[i16]);
            }
        }
        int i17 = (int) routeRule;
        a aVar = (a) ((v) n0.c(v.class));
        if (aVar.Ta()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(i17));
            aVar.ic(eventId, null, map, 0, arrayList, isRtReport, false, false);
        }
    }

    public static final void UR_AA7A(String eventId, long bizId, boolean isBatchReport, String[] keyArr, String[] valueArr) {
        o.g(eventId, "eventId");
        o.g(keyArr, "keyArr");
        o.g(valueArr, "valueArr");
        if (eventId.length() == 0) {
            return;
        }
        HashMap map = new HashMap();
        if (keyArr.length == valueArr.length) {
            int length = keyArr.length;
            for (int i16 = 0; i16 < length; i16++) {
                map.put(keyArr[i16], valueArr[i16]);
            }
        }
        ((a) ((v) n0.c(v.class))).Qb(eventId, null, map, (int) bizId, isBatchReport);
    }

    public static final void UR_D37D(int i16, String value) {
        o.g(value, "value");
        f.INSTANCE.kvStat(i16, value);
    }

    public static final void UR_F63A(int i16, int i17, int i18) {
        f.INSTANCE.t(i16, i17, i18);
    }
}
