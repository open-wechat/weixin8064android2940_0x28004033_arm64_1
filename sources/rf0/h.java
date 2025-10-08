package rf0;

import bv4.n0;
import bv4.w;
import com.tencent.mm.feature.api.discover.DiscoveryReddotFeatures;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.e0;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

@cv4.b
/* loaded from: classes8.dex */
public class h extends w implements rr.f {
    public h() {
        m2.j("Kara.DiscoveryReddotPredict", "initRet:%b", Boolean.valueOf(e.f344876f.e()));
    }

    public final Map aa(Map map, float f16) {
        HashMap map2 = new HashMap();
        String[] strArr = {"2", "2_3", "2_3_4", "2_3_5", "2_3_6", "2_3_7", "2_3_8", "2_4", "2_4_5", "2_4_6", "2_4_7", "2_4_8", "2_5", "2_5_6", "2_5_7", "2_5_8", "2_6", "2_6_7", "2_6_8", "2_7", "2_7_8", "2_8", "3", "3_4", "3_4_5", "3_4_6", "3_4_7", "3_4_8", "3_5", "3_5_6", "3_5_7", "3_5_8", "3_6", "3_6_7", "3_6_8", "3_7", "3_7_8", "3_8", "4", "4_5", "4_5_6", "4_5_7", "4_5_8", "4_6", "4_6_7", "4_6_8", "4_7", "4_7_8", "4_8", "5", "5_6", "5_6_7", "5_6_8", "5_7", "5_7_8", "5_8", "6", "6_7", "6_7_8", "6_8", "7", "7_8", "8"};
        for (int i16 = 0; i16 < 63; i16++) {
            map2.put(strArr[i16], Float.valueOf(0.0f));
        }
        if (map == null) {
            return map2;
        }
        if (((oy1.e) ((e0) n0.c(e0.class))).Ia("clicfg_discovery_reddot_predict_use_threshold", "0").equals("1")) {
            for (String str : map.keySet()) {
                float fFloatValue = ((Float) map.get(str)).floatValue();
                if (fFloatValue < f16) {
                    map.put(str, Float.valueOf(fFloatValue - 1.0f));
                }
            }
        }
        for (String str2 : map.keySet()) {
            for (String str3 : map2.keySet()) {
                if (str3.contains(str2)) {
                    map2.put(str3, Float.valueOf(((Float) map2.get(str3)).floatValue() + ((Float) map.get(str2)).floatValue()));
                }
            }
        }
        return map2;
    }

    public final void da(DiscoveryReddotFeatures discoveryReddotFeatures) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        if (discoveryReddotFeatures == null) {
            m2.e("Kara.DiscoveryReddotPredict", "preHandleFeature feature null", null);
            return;
        }
        discoveryReddotFeatures.browse_info_has_red = discoveryReddotFeatures.browse_info_reddot_info_has;
        discoveryReddotFeatures.finder_info_has_red = discoveryReddotFeatures.finder_info_reddot_info_has;
        discoveryReddotFeatures.game_center_info_has_red = discoveryReddotFeatures.game_center_info_reddot_info_has;
        discoveryReddotFeatures.live_info_has_red = discoveryReddotFeatures.live_info_reddot_info_has;
        discoveryReddotFeatures.search_info_has_red = discoveryReddotFeatures.search_info_reddot_info_has;
        discoveryReddotFeatures.ting_info_has_red = discoveryReddotFeatures.ting_info_reddot_info_has;
        for (Field field : discoveryReddotFeatures.getClass().getFields()) {
            if (field.getName().contains("_info_exitInterval") && field.getFloat(discoveryReddotFeatures) > 86400.0f) {
                field.setFloat(discoveryReddotFeatures, 86400.0f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void fa(java.lang.String r17, com.tencent.mm.feature.api.discover.DiscoveryReddotFeatures r18, rr.e r19) throws org.json.JSONException, java.lang.SecurityException, java.io.IOException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rf0.h.fa(java.lang.String, com.tencent.mm.feature.api.discover.DiscoveryReddotFeatures, rr.e):void");
    }
}
