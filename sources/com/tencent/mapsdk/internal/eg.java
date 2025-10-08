package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;
import com.tencent.mapsdk.internal.el;
import java.util.List;

/* loaded from: classes11.dex */
public final class eg extends el {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "detail")
    public a f30685a;

    public static class a extends el.a {

        /* renamed from: a, reason: collision with root package name */
        @Json(name = "styleTable")
        public C0019a f30686a;

        /* renamed from: com.tencent.mapsdk.internal.eg$a$a, reason: collision with other inner class name */
        public static class C0019a extends el.c {

            /* renamed from: a, reason: collision with root package name */
            @Json(name = "theme")
            public b f30687a;

            /* renamed from: b, reason: collision with root package name */
            @Json(name = "control")
            public C0020a f30688b;

            /* renamed from: com.tencent.mapsdk.internal.eg$a$a$a, reason: collision with other inner class name */
            public static final class C0020a extends el.c.a {

                /* renamed from: a, reason: collision with root package name */
                @Json(name = "maxIntensity")
                public double f30689a;

                /* renamed from: b, reason: collision with root package name */
                @Json(name = "minIntensity")
                public double f30690b;

                /* renamed from: c, reason: collision with root package name */
                @Json(name = "enable3D")
                public boolean f30691c;

                /* renamed from: d, reason: collision with root package name */
                @Json(name = "heightRange")
                public List<Double> f30692d;

                /* renamed from: e, reason: collision with root package name */
                @Json(name = "animated")
                public boolean f30693e;

                @Override // com.tencent.mapsdk.internal.el.c.a
                public final boolean a() {
                    List<Double> list;
                    return super.a() && (list = this.f30692d) != null && list.size() > 0;
                }
            }

            /* renamed from: com.tencent.mapsdk.internal.eg$a$a$b */
            public static class b extends JsonComposer {

                /* renamed from: a, reason: collision with root package name */
                @Json(name = "standard")
                public C0022b f30694a;

                /* renamed from: com.tencent.mapsdk.internal.eg$a$a$b$a, reason: collision with other inner class name */
                public static final class C0021a extends el.c.AbstractC0031c {

                    /* renamed from: a, reason: collision with root package name */
                    @Json(name = "gap")
                    public int f30695a;

                    /* renamed from: b, reason: collision with root package name */
                    @Json(name = "radius")
                    public int f30696b;

                    /* renamed from: c, reason: collision with root package name */
                    @Json(name = "shapeType")
                    public String f30697c;

                    /* renamed from: d, reason: collision with root package name */
                    @Json(name = "gradient")
                    public el.c.e f30698d;

                    /* renamed from: e, reason: collision with root package name */
                    @Json(name = "animation")
                    public el.c.d f30699e;
                }

                /* renamed from: com.tencent.mapsdk.internal.eg$a$a$b$b, reason: collision with other inner class name */
                public static class C0022b extends JsonComposer {

                    /* renamed from: a, reason: collision with root package name */
                    @Json(name = "defaultStyle")
                    public C0021a f30700a;
                }
            }

            @Override // com.tencent.mapsdk.internal.el.c
            public final boolean a() {
                return (!super.a() || this.f30687a == null || this.f30688b == null) ? false : true;
            }
        }

        @Override // com.tencent.mapsdk.internal.el.a
        public final boolean a() {
            C0019a c0019a;
            return super.a() && ef.Aggregation.a(this.f30731b) && (c0019a = this.f30686a) != null && c0019a.a();
        }
    }

    @Override // com.tencent.mapsdk.internal.el
    public final int a() {
        if (c()) {
            return this.f30685a.f30732c.f30733a;
        }
        return 0;
    }

    @Override // com.tencent.mapsdk.internal.el
    public final int b() {
        if (c()) {
            return this.f30685a.f30686a.f30751c;
        }
        return 0;
    }

    @Override // com.tencent.mapsdk.internal.el
    public final boolean c() {
        a aVar;
        return super.c() && (aVar = this.f30685a) != null && aVar.a();
    }
}
