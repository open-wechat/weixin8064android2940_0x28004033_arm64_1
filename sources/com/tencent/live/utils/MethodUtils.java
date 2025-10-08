package com.tencent.live.utils;

import com.tencent.live.TXLivePluginDef;
import com.tencent.live2.V2TXLiveDef;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes14.dex */
public class MethodUtils {
    private static final String TAG = "TRTCCloudFlutter";

    public static <T> T getMethodParams(MethodCall methodCall, MethodChannel.Result result, String str) throws JSONException {
        T t16 = (T) methodCall.argument(str);
        if (t16 == null) {
            result.error("Missing parameter", "Cannot find parameter `" + str + "` or `" + str + "` is null!", Integer.valueOf(TXLivePluginDef.ErrorCode.CODE_PARAMNOTFOUND));
            StringBuilder sb6 = new StringBuilder("TRTCCloudFlutter, |method=");
            sb6.append(methodCall.method);
            sb6.append("|arguments=null");
            Logger.premierPrint(4, sb6.toString());
        }
        return t16;
    }

    public static <T> T getParamCanBeNull(MethodCall methodCall, MethodChannel.Result result, String str) {
        return (T) methodCall.argument(str);
    }

    public static Map handleVideoFrame(V2TXLiveDef.V2TXLiveVideoFrame v2TXLiveVideoFrame) {
        HashMap map = new HashMap();
        map.put("pixelFormat", Integer.valueOf(v2TXLiveVideoFrame.pixelFormat.ordinal()));
        map.put("bufferType", Integer.valueOf(v2TXLiveVideoFrame.bufferType.ordinal()));
        map.put("width", Integer.valueOf(v2TXLiveVideoFrame.width));
        map.put("pixelFormat", Integer.valueOf(v2TXLiveVideoFrame.height));
        map.put("rotation", Integer.valueOf(v2TXLiveVideoFrame.rotation));
        V2TXLiveDef.V2TXLiveBufferType v2TXLiveBufferType = v2TXLiveVideoFrame.bufferType;
        if (v2TXLiveBufferType == V2TXLiveDef.V2TXLiveBufferType.V2TXLiveBufferTypeByteArray) {
            map.put("data", v2TXLiveVideoFrame.data);
        } else if (v2TXLiveBufferType == V2TXLiveDef.V2TXLiveBufferType.V2TXLiveBufferTypeTexture) {
            map.put("textureId", Integer.valueOf(v2TXLiveVideoFrame.texture.textureId));
        }
        return map;
    }
}
