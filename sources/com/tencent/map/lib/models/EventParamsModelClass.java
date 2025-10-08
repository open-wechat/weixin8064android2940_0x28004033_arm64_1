package com.tencent.map.lib.models;

import com.tencent.live.TXLivePluginDef;
import com.tencent.map.sdk.comps.vis.VisualLayer;
import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes11.dex */
public class EventParamsModelClass {

    public static class ClickEventParams extends EventParams {

        @Json(name = "clickedPosition")
        public float[] clickedPosition;

        @Json(name = TXLivePluginDef.ParamKey.CALL_MANAGER_ID_KEY)
        public String identifier;

        @Json(name = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)
        public String name;

        public ClickEventParams(String str, LatLng latLng, String str2, String str3) {
            this.eventType = VisualLayer.OnLayerStatusChangedListener.EventType.ON_CLICK;
            this.layerId = str;
            this.clickedPosition = new float[]{(float) latLng.getLatitude(), 0.0f};
            this.clickedPosition[1] = (float) latLng.getLongitude();
            this.identifier = str2;
            this.name = str3;
        }
    }

    public static class EventParams extends JsonComposer {

        @Json(name = "eventType")
        public String eventType;

        @Json(name = "layerId")
        public String layerId;
    }

    public static class LoadFinishEventParams extends EventParams {
        public int errorCode;
        public String errorMsg;

        public enum LoadFinishInfo {
            ok(0, ""),
            errNetwork(1, VisualLayer.OnLayerStatusChangedListener.LayerStatusMsg.MSG_ERR_NETWORK),
            errAuth(2, VisualLayer.OnLayerStatusChangedListener.LayerStatusMsg.MSG_ERR_AUTH),
            errDataDecode(3, VisualLayer.OnLayerStatusChangedListener.LayerStatusMsg.MSG_ERR_DATA_DECODE),
            errDataAvailable(4, VisualLayer.OnLayerStatusChangedListener.LayerStatusMsg.MSG_ERR_DATA_AVAILABLE),
            errInternal(20, VisualLayer.OnLayerStatusChangedListener.LayerStatusMsg.MSG_ERR_INTERNAL_ERROR);

            private int errorCode;
            private String errorMsg;

            LoadFinishInfo(int i16, String str) {
                this.errorCode = i16;
                this.errorMsg = str;
            }

            public static LoadFinishInfo getById(int i16) {
                for (LoadFinishInfo loadFinishInfo : values()) {
                    if (loadFinishInfo.checkStatus(i16)) {
                        return loadFinishInfo;
                    }
                }
                return ok;
            }

            public final boolean checkStatus(int i16) {
                return this.errorCode == i16;
            }

            public final int getErrorCode() {
                return this.errorCode;
            }

            public final String getErrorMsg() {
                return this.errorMsg;
            }
        }

        public LoadFinishEventParams(String str, LoadFinishInfo loadFinishInfo) {
            this.eventType = VisualLayer.OnLayerStatusChangedListener.EventType.ON_LAYER_LOAD_FINISH;
            this.layerId = str;
            this.errorCode = loadFinishInfo.errorCode;
            this.errorMsg = loadFinishInfo.errorMsg;
        }
    }

    public static class TranslateAnimationCompleteEventParams extends EventParams {
        public TranslateAnimationCompleteEventParams(String str) {
            this.eventType = VisualLayer.OnLayerStatusChangedListener.EventType.ON_TRANSLATEANIMATION_COMPLETE;
            this.layerId = str;
        }
    }
}
