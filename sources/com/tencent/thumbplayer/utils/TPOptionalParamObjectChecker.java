package com.tencent.thumbplayer.utils;

import com.tencent.thumbplayer.api.TPAudioAttributes;
import com.tencent.thumbplayer.api.TPCommonEnum;
import com.tencent.thumbplayer.api.TPJitterBufferConfig;
import com.tencent.thumbplayer.api.TPSubtitleRenderModel;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class TPOptionalParamObjectChecker {
    private static final HashMap<Integer, Class> mMapKeyToClass;

    static {
        HashMap<Integer, Class> map = new HashMap<>();
        mMapKeyToClass = map;
        map.put(414, TPAudioAttributes.class);
        map.put(507, TPSubtitleRenderModel.class);
        map.put(140, TPJitterBufferConfig.class);
    }

    public static boolean checkObjectType(@TPCommonEnum.TPOptionalId int i16, Object obj) {
        Class cls;
        return (obj == null || (cls = mMapKeyToClass.get(Integer.valueOf(i16))) == null || obj.getClass() != cls) ? false : true;
    }
}
