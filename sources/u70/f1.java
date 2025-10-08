package u70;

import java.util.Map;
import wq4.i95;

/* loaded from: classes.dex */
public final class f1 {
    public f1(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Map map, int i16, i95 data) {
        kotlin.jvm.internal.o.g(map, "map");
        kotlin.jvm.internal.o.g(data, "data");
        int iA = l2.a(data);
        if (i16 != 1) {
            if (i16 != 2) {
                if (i16 != 3) {
                    return;
                }
                map.put("has_candidate_photo", 1);
                map.put("candidate_photo_source", Integer.valueOf(iA));
                return;
            }
            String string = data.getString(1);
            if (string == null || wk5.n0.K(string)) {
                return;
            }
            map.put("has_candidate_phone", 1);
            map.put("candidate_phone_source", Integer.valueOf(iA));
            return;
        }
        String string2 = data.getString(0);
        if (string2 == null || wk5.n0.K(string2)) {
            return;
        }
        long j16 = data.getLong(3);
        if (j16 == 1) {
            map.put("has_candidate_cn", 1);
            map.put("candidate_cn_source", Integer.valueOf(iA));
            return;
        }
        if (j16 == 2) {
            map.put("has_candidate_en", 1);
            map.put("candidate_en_source", Integer.valueOf(iA));
        } else if (j16 == 3) {
            map.put("has_candidate_position", 1);
            map.put("candidate_position_source", Integer.valueOf(iA));
        } else if (j16 == 4) {
            map.put("has_candidate_institution", 1);
            map.put("candidate_institution_source", Integer.valueOf(iA));
        }
    }
}
