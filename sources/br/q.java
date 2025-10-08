package br;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import ph5.n0;
import vj.u7;
import yo.u0;

@cv4.b
/* loaded from: classes4.dex */
public final class q extends bv4.w implements u7 {
    public vq.b aa(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        if (kotlin.jvm.internal.o.b(key, "check_file")) {
            return new wq.a();
        }
        if (kotlin.jvm.internal.o.b(key, "check_permission")) {
            return new wq.c();
        }
        return null;
    }

    public u0 da(long j16, String videoSavePath, String coverPath) {
        kotlin.jvm.internal.o.g(videoSavePath, "videoSavePath");
        kotlin.jvm.internal.o.g(coverPath, "coverPath");
        return oo.b.f321161a.b(j16, videoSavePath, coverPath);
    }

    public HashMap fa(List mediaIdList) {
        kotlin.jvm.internal.o.g(mediaIdList, "mediaIdList");
        oo.b bVar = oo.b.f321161a;
        List<Long> listT0 = n0.T0(mediaIdList);
        fs4.m mVar = fs4.m.f233264a;
        StringBuilder sb6 = new StringBuilder("isBatchLivePhoto before check cache size is ");
        ArrayList arrayList = (ArrayList) listT0;
        sb6.append(arrayList.size());
        m2.j("MicroMsg.MMLivePhotoCore", sb6.toString(), null);
        HashMap map = new HashMap();
        if (!arrayList.isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                HashMap<Long, Boolean> mapIsLivePhoto = oo.b.f321162b.isLivePhoto(listT0);
                m2.j("MicroMsg.MMLivePhotoCore", "isBatchLivePhoto costTime: " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("count", arrayList.size());
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                mVar.a("is_livePhoto", 0, jCurrentTimeMillis2, string);
                kotlin.jvm.internal.o.d(mapIsLivePhoto);
                for (Map.Entry<Long, Boolean> entry : mapIsLivePhoto.entrySet()) {
                    Long key = entry.getKey();
                    Boolean value = entry.getValue();
                    kotlin.jvm.internal.o.d(key);
                    kotlin.jvm.internal.o.d(value);
                    map.put(key, value);
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.MMLivePhotoCore", "isBatchLivePhoto api exception " + e16.getMessage(), null);
                fs4.m.b(mVar, "is_livePhoto", -1, System.currentTimeMillis() - jCurrentTimeMillis, null, 8, null);
            }
        }
        return map;
    }
}
