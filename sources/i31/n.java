package i31;

import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class n extends z0 {
    public static final int CTRL_INDEX = 668;
    public static final String NAME = "isGameRecorderSupported";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        m2.j("MicroMsg.WAGameJsApiScreenRecorderSupport", "hy: trigger call whether is support screen recording", null);
        HashMap map = new HashMap(2);
        Boolean bool = Boolean.TRUE;
        map.put("isVolumeSupported", bool);
        map.put("isAtempoSupported", bool);
        map.put("isFrameSupported", bool);
        map.put("isSoundSupported", bool);
        return r("ok", map);
    }
}
