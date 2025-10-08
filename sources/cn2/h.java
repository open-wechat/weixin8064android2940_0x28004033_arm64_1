package cn2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes13.dex */
public final class h {
    public h(kotlin.jvm.internal.i iVar) {
    }

    public final void a(String str, HashMap map, int i16) {
        try {
            h hVar = t.f25474v;
            m2.j("MicroMsg.FinderRecordBeautifyPlugin", "extractJsonToMap: " + str, null);
            lf0.g gVar = new lf0.g(str);
            map.put(0, Integer.valueOf(gVar.optInt("skin_smooth", i16)));
            map.put(1, Integer.valueOf(gVar.optInt("face_morph", i16)));
            map.put(4, Integer.valueOf(gVar.optInt("eye_morph", i16)));
            map.put(2, Integer.valueOf(gVar.optInt("skin_bright", i16)));
            map.put(5, Integer.valueOf(gVar.optInt("eye_bright", i16)));
            map.put(3, Integer.valueOf(gVar.optInt("rosy", i16)));
            map.put(6, Integer.valueOf(gVar.optInt("eye_pouch", i16)));
            map.put(7, Integer.valueOf(gVar.optInt("smile_folds", i16)));
            map.put(8, Integer.valueOf(gVar.optInt("sharpen", i16)));
            map.put(9, Integer.valueOf(gVar.optInt("teeth_bright", i16)));
            map.put(10, Integer.valueOf(gVar.optInt("small_head", i16)));
            map.put(11, Integer.valueOf(gVar.optInt("cheek_bone", i16)));
            map.put(12, Integer.valueOf(gVar.optInt("lower_jawbone", i16)));
            map.put(13, Integer.valueOf(gVar.optInt("wing_of_nose", i16)));
        } catch (Exception e16) {
            h hVar2 = t.f25474v;
            m2.n("MicroMsg.FinderRecordBeautifyPlugin", e16, "json error: ", new Object[0]);
        }
    }
}
