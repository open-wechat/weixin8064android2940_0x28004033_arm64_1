package com.tencent.map.lib.models;

import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngListDeserializer;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import oa.b;

/* loaded from: classes11.dex */
public class CommonParamsModelClass {

    public static class AmbientLightParams extends JsonComposer {

        @Json(name = "color")
        public MonoColorParams color;

        @Json(name = "intensity")
        public float intensity;
    }

    public static class AnimationInfo extends JsonComposer {

        @Json(name = "duration")
        float duration;

        @Json(name = b.INDEX)
        int index;

        @Json(name = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)
        String name;

        public AnimationInfo(int i16, String str, float f16) {
            this.index = i16;
            this.name = str;
            this.duration = f16;
        }
    }

    public static class DirectionalParams extends JsonComposer {

        /* renamed from: x */
        @Json(name = "x")
        public float f30106x;

        /* renamed from: y */
        @Json(name = "y")
        public float f30107y;

        /* renamed from: z */
        @Json(name = "z")
        public float f30108z;
    }

    public static class EnableClickParams extends JsonComposer {

        @Json(name = "enabled")
        public boolean enabled;
    }

    public static class EnableUnlitParams extends JsonComposer {

        @Json(name = "enabled")
        public boolean enabled;
    }

    public static class ExposureParams extends JsonComposer {

        @Json(name = "exposure")
        public float exposure;
    }

    public static class MaterialVariantIndexParams extends JsonComposer {

        @Json(name = b.INDEX)
        public int variantIndex;
    }

    public static class MaterialVariantInfo extends JsonComposer {

        @Json(name = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)
        public String variantName;
    }

    public static class MaterialVariantsInfoParams extends JsonComposer {

        @Json(name = "materialVariantsInfo")
        public List<MaterialVariantInfo> materialVariantInfoList;
    }

    public static class MonoColorParams extends JsonComposer {

        /* renamed from: b */
        @Json(name = "b")
        public float f30109b;

        /* renamed from: g */
        @Json(name = "g")
        public float f30110g;

        /* renamed from: r */
        @Json(name = "r")
        public float f30111r;
    }

    public static class PixelBoundParams extends JsonComposer {

        @Json(name = "height")
        public int height;

        @Json(name = "width")
        public int width;
    }

    public static class PlaySkeletonAnimationParams extends JsonComposer {

        @Json(name = b.INDEX)
        public int index;

        @Json(name = "repeat")
        public boolean repeat;

        @Json(name = TPReportKeys.Common.COMMON_NETWORK_SPEED)
        public float speed;
    }

    public static class PositionParams extends JsonComposer {

        @Json(name = "altitude")
        public double altitude;

        @Json(name = "lat")
        public double lat;

        @Json(name = "lng")
        public double lng;
    }

    public static class RotationParams extends JsonComposer {

        @Json(name = "rotationX")
        public float rotationX;

        @Json(name = "rotationY")
        public float rotationY;

        @Json(name = "rotationZ")
        public float rotationZ;
    }

    public static class ScaleParams extends JsonComposer {

        @Json(name = "scale")
        public float scale;
    }

    public static class SkeletonAnimationParams extends JsonComposer {

        @Json(name = "animationInfo")
        List<AnimationInfo> animationInfoList;
    }

    public static class SpotOrDirectionalLightParams extends JsonComposer {

        @Json(name = "color")
        public MonoColorParams color;

        @Json(name = TencentLocation.EXTRA_DIRECTION)
        public DirectionalParams direction;

        @Json(name = "intensity")
        public float intensity;

        @Json(name = "type")
        public int type;
    }

    public static class StartTranslateAnimationParams extends JsonComposer {

        @Json(name = "duration")
        public float duration;

        @Json(name = "initRotation")
        public float initRotation;

        @Json(name = "needRotate")
        public boolean needRotate;

        @Json(deserializer = LatLngListDeserializer.class, name = "positions")
        public List<LatLng> positions;
    }

    public static class VisibleParams extends JsonComposer {

        @Json(name = "isVisible")
        public boolean isVisible;
    }

    public static class ZoomLevelRangeParams extends JsonComposer {

        @Json(name = "maxLevel")
        public int maxLevel;

        @Json(name = "minLevel")
        public int minLevel;
    }
}
