package j7;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes14.dex */
public abstract class i3 {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f277826a;

    static {
        HashMap map = new HashMap(10);
        f277826a = map;
        map.put(LiteAppCenter.FRAMEWORK_TYPE_NONE, a0.none);
        map.put("xMinYMin", a0.xMinYMin);
        map.put("xMidYMin", a0.xMidYMin);
        map.put("xMaxYMin", a0.xMaxYMin);
        map.put("xMinYMid", a0.xMinYMid);
        map.put("xMidYMid", a0.xMidYMid);
        map.put("xMaxYMid", a0.xMaxYMid);
        map.put("xMinYMax", a0.xMinYMax);
        map.put("xMidYMax", a0.xMidYMax);
        map.put("xMaxYMax", a0.xMaxYMax);
    }
}
