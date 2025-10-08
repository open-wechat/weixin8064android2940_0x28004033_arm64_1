package com.tencent.mapsdk.internal;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.map.sdk.utilities.visualization.datamodels.WeightedLatLng;
import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;
import com.tencent.map.tools.json.annotation.JsonType;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngDeserializer;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngListDeserializer;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class el extends JsonComposer {

    /* renamed from: b, reason: collision with root package name */
    @Json(name = "info")
    public b f30730b;

    public static class a extends JsonComposer {

        /* renamed from: b, reason: collision with root package name */
        @Json(name = "layerType")
        public String f30731b;

        /* renamed from: c, reason: collision with root package name */
        @Json(name = "data")
        public C0029a f30732c;

        /* renamed from: com.tencent.mapsdk.internal.el$a$a, reason: collision with other inner class name */
        public static class C0029a extends JsonComposer {

            /* renamed from: a, reason: collision with root package name */
            @Json(name = ProviderConstants.API_COLNAME_FEATURE_VERSION)
            public int f30733a;

            /* renamed from: b, reason: collision with root package name */
            @Json(name = "default")
            public List<AbstractC0030a> f30734b;

            @JsonType(deserializer = ei.class)
            /* renamed from: com.tencent.mapsdk.internal.el$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC0030a extends JsonComposer {

                /* renamed from: a, reason: collision with root package name */
                @Json(name = "type")
                public String f30735a;

                /* renamed from: b, reason: collision with root package name */
                public String f30736b;
            }

            /* renamed from: com.tencent.mapsdk.internal.el$a$a$b */
            public static class b extends AbstractC0030a {

                /* renamed from: c, reason: collision with root package name */
                @Json(deserializer = LatLngListDeserializer.class, name = "coordinates")
                public List<LatLng> f30737c;

                /* renamed from: d, reason: collision with root package name */
                @Json(name = "weight")
                public int f30738d;
            }

            /* renamed from: com.tencent.mapsdk.internal.el$a$a$c */
            public static class c extends AbstractC0030a {

                /* renamed from: c, reason: collision with root package name */
                @Json(name = "url")
                public String f30739c;

                /* renamed from: d, reason: collision with root package name */
                @Json(name = "astcUrl")
                public String f30740d;

                /* renamed from: e, reason: collision with root package name */
                @Json(name = "ktx2Url")
                public String f30741e;

                /* renamed from: f, reason: collision with root package name */
                @Json(name = TPReportKeys.PlayerStep.PLAYER_FORMAT)
                public String f30742f;

                /* renamed from: g, reason: collision with root package name */
                @Json(name = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)
                public String f30743g;

                /* renamed from: h, reason: collision with root package name */
                @Json(name = "targetName")
                public String f30744h;

                /* renamed from: i, reason: collision with root package name */
                @Json(name = d4.COL_ID)
                public String f30745i;
            }

            /* renamed from: com.tencent.mapsdk.internal.el$a$a$d */
            public static class d extends AbstractC0030a {

                /* renamed from: c, reason: collision with root package name */
                @Json(deserializer = LatLngDeserializer.class, name = "coordinates")
                public LatLng f30746c;

                /* renamed from: d, reason: collision with root package name */
                @Json(name = "weight")
                public int f30747d;
            }

            /* renamed from: com.tencent.mapsdk.internal.el$a$a$e */
            public static class e extends AbstractC0030a {

                /* renamed from: c, reason: collision with root package name */
                @Json(deserializer = eo.class, name = "coordinates")
                public List<WeightedLatLng> f30748c;
            }

            private boolean a() {
                List<AbstractC0030a> list = this.f30734b;
                return list != null && list.size() > 0;
            }
        }

        public boolean a() {
            C0029a c0029a = this.f30732c;
            if (c0029a != null) {
                List<C0029a.AbstractC0030a> list = c0029a.f30734b;
                if (list != null && list.size() > 0) {
                    return true;
                }
            }
            return false;
        }
    }

    public static class b extends JsonComposer {

        /* renamed from: a, reason: collision with root package name */
        @Json(name = "error")
        public int f30749a;

        /* renamed from: b, reason: collision with root package name */
        @Json(name = "msg")
        public String f30750b;
    }

    public static abstract class c extends JsonComposer {

        /* renamed from: c, reason: collision with root package name */
        @Json(name = ProviderConstants.API_COLNAME_FEATURE_VERSION)
        public int f30751c;

        /* renamed from: d, reason: collision with root package name */
        @Json(name = "mapping")
        public b f30752d;

        public static abstract class a extends JsonComposer {

            /* renamed from: f, reason: collision with root package name */
            @Json(name = "displayLevel")
            public int f30753f;

            /* renamed from: g, reason: collision with root package name */
            @Json(name = "zIndex")
            public int f30754g;

            /* renamed from: h, reason: collision with root package name */
            @Json(name = "hidden")
            public boolean f30755h;

            /* renamed from: i, reason: collision with root package name */
            @Json(name = "opacity")
            public double f30756i;

            /* renamed from: j, reason: collision with root package name */
            @Json(name = "maxZoom")
            public int f30757j;

            /* renamed from: k, reason: collision with root package name */
            @Json(name = "minZoom")
            public int f30758k;

            /* renamed from: l, reason: collision with root package name */
            @Json(name = "themeName")
            public String f30759l;

            public boolean a() {
                return true;
            }
        }

        public static class b extends JsonComposer {

            /* renamed from: a, reason: collision with root package name */
            @Json(name = "rule")
            public a f30760a;

            public static class a extends JsonComposer {

                /* renamed from: a, reason: collision with root package name */
                @Json(name = "default")
                public String f30761a;
            }
        }

        /* renamed from: com.tencent.mapsdk.internal.el$c$c, reason: collision with other inner class name */
        public static abstract class AbstractC0031c extends JsonComposer {
        }

        public static class d extends JsonComposer {

            /* renamed from: c, reason: collision with root package name */
            @Json(name = "duration")
            public double f30762c;

            private boolean a() {
                return this.f30762c >= 0.0d;
            }
        }

        public static class e extends JsonComposer {

            /* renamed from: a, reason: collision with root package name */
            @Json(name = "points")
            public List<Double> f30763a;

            /* renamed from: b, reason: collision with root package name */
            @Json(name = "colors")
            public List<Integer> f30764b;

            private boolean a() {
                List<Integer> list;
                List<Double> list2 = this.f30763a;
                return list2 != null && list2.size() > 0 && (list = this.f30764b) != null && list.size() > 0;
            }
        }

        public static class f extends JsonComposer {

            /* renamed from: a, reason: collision with root package name */
            @Json(name = "type")
            public int f30765a;

            private static boolean a() {
                return true;
            }
        }

        public boolean a() {
            return true;
        }
    }

    public abstract int a();

    public abstract int b();

    public boolean c() {
        b bVar = this.f30730b;
        return bVar != null && bVar.f30749a == 0;
    }
}
