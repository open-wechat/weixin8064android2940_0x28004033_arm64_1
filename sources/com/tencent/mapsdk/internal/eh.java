package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;
import com.tencent.mapsdk.internal.el;

/* loaded from: classes11.dex */
public final class eh extends el {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "detail")
    public a f30701a;

    public static class a extends el.a {

        /* renamed from: a, reason: collision with root package name */
        @Json(name = "styleTable")
        public C0023a f30702a;

        /* renamed from: com.tencent.mapsdk.internal.eh$a$a, reason: collision with other inner class name */
        public static class C0023a extends el.c {

            /* renamed from: a, reason: collision with root package name */
            @Json(name = "theme")
            public b f30703a;

            /* renamed from: b, reason: collision with root package name */
            @Json(name = "control")
            public C0024a f30704b;

            /* renamed from: com.tencent.mapsdk.internal.eh$a$a$a, reason: collision with other inner class name */
            public static final class C0024a extends el.c.a {

                /* renamed from: a, reason: collision with root package name */
                @Json(name = "enable3D")
                public boolean f30705a;

                /* renamed from: b, reason: collision with root package name */
                @Json(name = "animated")
                public boolean f30706b;

                /* renamed from: c, reason: collision with root package name */
                @Json(name = "animation")
                public C0025a f30707c;

                /* renamed from: com.tencent.mapsdk.internal.eh$a$a$a$a, reason: collision with other inner class name */
                public static class C0025a extends JsonComposer {

                    /* renamed from: a, reason: collision with root package name */
                    @Json(name = "highlightDuration")
                    public double f30708a;

                    /* renamed from: b, reason: collision with root package name */
                    @Json(name = "highlightColor")
                    public int f30709b;

                    /* renamed from: c, reason: collision with root package name */
                    @Json(name = "duration")
                    public double f30710c;
                }
            }

            /* renamed from: com.tencent.mapsdk.internal.eh$a$a$b */
            public static class b extends JsonComposer {

                /* renamed from: a, reason: collision with root package name */
                @Json(name = "standard")
                public C0028b f30711a;

                /* renamed from: com.tencent.mapsdk.internal.eh$a$a$b$a, reason: collision with other inner class name */
                public static final class C0026a extends el.c.AbstractC0031c {

                    /* renamed from: a, reason: collision with root package name */
                    @Json(name = "width")
                    public int f30712a;

                    /* renamed from: b, reason: collision with root package name */
                    @Json(name = "radian")
                    public double f30713b;

                    /* renamed from: c, reason: collision with root package name */
                    @Json(name = "gradient")
                    public el.c.e f30714c;

                    /* renamed from: d, reason: collision with root package name */
                    @Json(name = "animation")
                    public C0027a f30715d;

                    /* renamed from: com.tencent.mapsdk.internal.eh$a$a$b$a$a, reason: collision with other inner class name */
                    public static final class C0027a extends el.c.d {

                        /* renamed from: a, reason: collision with root package name */
                        @Json(name = "highlightDuration")
                        public double f30716a;

                        /* renamed from: b, reason: collision with root package name */
                        @Json(name = "highlightColor")
                        public int f30717b;
                    }
                }

                /* renamed from: com.tencent.mapsdk.internal.eh$a$a$b$b, reason: collision with other inner class name */
                public static class C0028b extends JsonComposer {

                    /* renamed from: a, reason: collision with root package name */
                    @Json(name = "defaultStyle")
                    public C0026a f30718a;
                }
            }
        }

        @Override // com.tencent.mapsdk.internal.el.a
        public final boolean a() {
            C0023a c0023a;
            return super.a() && ef.ArcLine.a(this.f30731b) && (c0023a = this.f30702a) != null && c0023a.a();
        }
    }

    @Override // com.tencent.mapsdk.internal.el
    public final int a() {
        if (c()) {
            return this.f30701a.f30732c.f30733a;
        }
        return 0;
    }

    @Override // com.tencent.mapsdk.internal.el
    public final int b() {
        if (c()) {
            return this.f30701a.f30702a.f30751c;
        }
        return 0;
    }

    @Override // com.tencent.mapsdk.internal.el
    public final boolean c() {
        a aVar;
        return super.c() && (aVar = this.f30701a) != null && aVar.a();
    }
}
