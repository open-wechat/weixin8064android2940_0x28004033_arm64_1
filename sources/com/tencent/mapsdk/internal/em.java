package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;
import com.tencent.mapsdk.internal.el;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngDeserializer;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngListDeserializer;
import java.util.List;

/* loaded from: classes11.dex */
public class em extends el {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "detail")
    public a f30766a;

    public static class a extends el.a {

        /* renamed from: a, reason: collision with root package name */
        @Json(name = "styleTable")
        public C0032a f30767a;

        /* renamed from: com.tencent.mapsdk.internal.em$a$a, reason: collision with other inner class name */
        public static class C0032a extends el.c {

            /* renamed from: a, reason: collision with root package name */
            @Json(name = "theme")
            public b f30768a;

            /* renamed from: b, reason: collision with root package name */
            @Json(name = "control")
            public C0033a f30769b;

            /* renamed from: com.tencent.mapsdk.internal.em$a$a$a, reason: collision with other inner class name */
            public static final class C0033a extends el.c.a {
            }

            /* renamed from: com.tencent.mapsdk.internal.em$a$a$b */
            public static class b extends JsonComposer {

                /* renamed from: a, reason: collision with root package name */
                @Json(name = "standard")
                public C0035b f30770a;

                /* renamed from: com.tencent.mapsdk.internal.em$a$a$b$a, reason: collision with other inner class name */
                public static final class C0034a extends el.c.AbstractC0031c {

                    /* renamed from: a, reason: collision with root package name */
                    @Json(deserializer = LatLngDeserializer.class, name = "position")
                    public LatLng f30771a;

                    /* renamed from: b, reason: collision with root package name */
                    @Json(name = FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION)
                    public List<Double> f30772b;

                    /* renamed from: c, reason: collision with root package name */
                    @Json(name = "scale")
                    public double f30773c;

                    /* renamed from: d, reason: collision with root package name */
                    @Json(name = "autoScale")
                    public boolean f30774d;

                    /* renamed from: e, reason: collision with root package name */
                    @Json(name = "pixelBound")
                    public List<Integer> f30775e;

                    /* renamed from: f, reason: collision with root package name */
                    @Json(deserializer = LatLngListDeserializer.class, name = "pedestal")
                    public List<LatLng> f30776f;

                    /* renamed from: g, reason: collision with root package name */
                    @Json(name = "animation")
                    public el.c.f f30777g;

                    /* renamed from: h, reason: collision with root package name */
                    @Json(name = "exposure")
                    public double f30778h;
                }

                /* renamed from: com.tencent.mapsdk.internal.em$a$a$b$b, reason: collision with other inner class name */
                public static class C0035b extends JsonComposer {

                    /* renamed from: a, reason: collision with root package name */
                    @Json(name = "defaultStyle")
                    public C0034a f30779a;
                }
            }

            @Override // com.tencent.mapsdk.internal.el.c
            public final boolean a() {
                return (!super.a() || this.f30768a == null || this.f30769b == null) ? false : true;
            }
        }

        @Override // com.tencent.mapsdk.internal.el.a
        public final boolean a() {
            C0032a c0032a;
            return super.a() && ef.GLModel.a(this.f30731b) && (c0032a = this.f30767a) != null && c0032a.a();
        }
    }

    @Override // com.tencent.mapsdk.internal.el
    public final int a() {
        if (c()) {
            return this.f30766a.f30732c.f30733a;
        }
        return 0;
    }

    @Override // com.tencent.mapsdk.internal.el
    public final int b() {
        if (c()) {
            return this.f30766a.f30767a.f30751c;
        }
        return 0;
    }

    @Override // com.tencent.mapsdk.internal.el
    public final boolean c() {
        a aVar;
        return super.c() && (aVar = this.f30766a) != null && aVar.a();
    }
}
