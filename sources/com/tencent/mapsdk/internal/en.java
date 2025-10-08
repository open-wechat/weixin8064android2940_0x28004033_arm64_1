package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;
import com.tencent.mapsdk.internal.el;
import java.util.List;

/* loaded from: classes11.dex */
public final class en extends el {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "detail")
    public a f30780a;

    public static class a extends el.a {

        /* renamed from: a, reason: collision with root package name */
        @Json(name = "styleTable")
        public C0036a f30781a;

        /* renamed from: com.tencent.mapsdk.internal.en$a$a, reason: collision with other inner class name */
        public static class C0036a extends el.c {

            /* renamed from: a, reason: collision with root package name */
            @Json(name = "theme")
            public b f30782a;

            /* renamed from: b, reason: collision with root package name */
            @Json(name = "control")
            public C0037a f30783b;

            /* renamed from: com.tencent.mapsdk.internal.en$a$a$a, reason: collision with other inner class name */
            public static final class C0037a extends el.c.a {

                /* renamed from: a, reason: collision with root package name */
                @Json(name = "maxIntensity")
                public double f30784a;

                /* renamed from: b, reason: collision with root package name */
                @Json(name = "minIntensity")
                public double f30785b;

                /* renamed from: c, reason: collision with root package name */
                @Json(name = "enable3D")
                public boolean f30786c;

                /* renamed from: d, reason: collision with root package name */
                @Json(name = "heightRange")
                public List<Double> f30787d;

                /* renamed from: e, reason: collision with root package name */
                @Json(name = "animated")
                public boolean f30788e;

                @Override // com.tencent.mapsdk.internal.el.c.a
                public final boolean a() {
                    List<Double> list;
                    return super.a() && (list = this.f30787d) != null && list.size() > 0;
                }
            }

            /* renamed from: com.tencent.mapsdk.internal.en$a$a$b */
            public static class b extends JsonComposer {

                /* renamed from: a, reason: collision with root package name */
                @Json(name = "standard")
                public C0039b f30789a;

                /* renamed from: com.tencent.mapsdk.internal.en$a$a$b$a, reason: collision with other inner class name */
                public static final class C0038a extends el.c.AbstractC0031c {

                    /* renamed from: a, reason: collision with root package name */
                    @Json(name = "radius")
                    public int f30790a;

                    /* renamed from: b, reason: collision with root package name */
                    @Json(name = "gradient")
                    public el.c.e f30791b;

                    /* renamed from: c, reason: collision with root package name */
                    @Json(name = "animation")
                    public el.c.d f30792c;

                    private boolean a() {
                        el.c.e eVar;
                        el.c.d dVar;
                        List<Integer> list;
                        if (this.f30790a > 0 && (eVar = this.f30791b) != null) {
                            List<Double> list2 = eVar.f30763a;
                            if ((list2 != null && list2.size() > 0 && (list = eVar.f30764b) != null && list.size() > 0) && (dVar = this.f30792c) != null) {
                                if (dVar.f30762c >= 0.0d) {
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                }

                /* renamed from: com.tencent.mapsdk.internal.en$a$a$b$b, reason: collision with other inner class name */
                public static class C0039b extends JsonComposer {

                    /* renamed from: a, reason: collision with root package name */
                    @Json(name = "defaultStyle")
                    public C0038a f30793a;

                    /* JADX WARN: Removed duplicated region for block: B:27:0x003a  */
                    /* JADX WARN: Removed duplicated region for block: B:29:0x003d A[RETURN] */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    private boolean a() {
                        /*
                            r8 = this;
                            com.tencent.mapsdk.internal.en$a$a$b$a r0 = r8.f30793a
                            r1 = 0
                            if (r0 == 0) goto L3e
                            int r2 = r0.f30790a
                            r3 = 1
                            if (r2 <= 0) goto L3a
                            com.tencent.mapsdk.internal.el$c$e r2 = r0.f30791b
                            if (r2 == 0) goto L3a
                            java.util.List<java.lang.Double> r4 = r2.f30763a
                            if (r4 == 0) goto L24
                            int r4 = r4.size()
                            if (r4 <= 0) goto L24
                            java.util.List<java.lang.Integer> r2 = r2.f30764b
                            if (r2 == 0) goto L24
                            int r2 = r2.size()
                            if (r2 <= 0) goto L24
                            r2 = r3
                            goto L25
                        L24:
                            r2 = r1
                        L25:
                            if (r2 == 0) goto L3a
                            com.tencent.mapsdk.internal.el$c$d r0 = r0.f30792c
                            if (r0 == 0) goto L3a
                            double r4 = r0.f30762c
                            r6 = 0
                            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                            if (r0 < 0) goto L35
                            r0 = r3
                            goto L36
                        L35:
                            r0 = r1
                        L36:
                            if (r0 == 0) goto L3a
                            r0 = r3
                            goto L3b
                        L3a:
                            r0 = r1
                        L3b:
                            if (r0 == 0) goto L3e
                            return r3
                        L3e:
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.en.a.C0036a.b.C0039b.a():boolean");
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:29:0x003e  */
                /* JADX WARN: Removed duplicated region for block: B:31:0x0041  */
                /* JADX WARN: Removed duplicated region for block: B:32:0x0043  */
                /* JADX WARN: Removed duplicated region for block: B:34:0x0046 A[RETURN] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                private boolean a() {
                    /*
                        r7 = this;
                        com.tencent.mapsdk.internal.en$a$a$b$b r0 = r7.f30789a
                        r1 = 0
                        if (r0 == 0) goto L47
                        com.tencent.mapsdk.internal.en$a$a$b$a r0 = r0.f30793a
                        r2 = 1
                        if (r0 == 0) goto L43
                        int r3 = r0.f30790a
                        if (r3 <= 0) goto L3e
                        com.tencent.mapsdk.internal.el$c$e r3 = r0.f30791b
                        if (r3 == 0) goto L3e
                        java.util.List<java.lang.Double> r4 = r3.f30763a
                        if (r4 == 0) goto L28
                        int r4 = r4.size()
                        if (r4 <= 0) goto L28
                        java.util.List<java.lang.Integer> r3 = r3.f30764b
                        if (r3 == 0) goto L28
                        int r3 = r3.size()
                        if (r3 <= 0) goto L28
                        r3 = r2
                        goto L29
                    L28:
                        r3 = r1
                    L29:
                        if (r3 == 0) goto L3e
                        com.tencent.mapsdk.internal.el$c$d r0 = r0.f30792c
                        if (r0 == 0) goto L3e
                        double r3 = r0.f30762c
                        r5 = 0
                        int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                        if (r0 < 0) goto L39
                        r0 = r2
                        goto L3a
                    L39:
                        r0 = r1
                    L3a:
                        if (r0 == 0) goto L3e
                        r0 = r2
                        goto L3f
                    L3e:
                        r0 = r1
                    L3f:
                        if (r0 == 0) goto L43
                        r0 = r2
                        goto L44
                    L43:
                        r0 = r1
                    L44:
                        if (r0 == 0) goto L47
                        return r2
                    L47:
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.en.a.C0036a.b.a():boolean");
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x0048  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x004b  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x004d  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x0050  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x0052  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x0055  */
            @Override // com.tencent.mapsdk.internal.el.c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final boolean a() {
                /*
                    r7 = this;
                    boolean r0 = super.a()
                    r1 = 0
                    if (r0 == 0) goto L60
                    com.tencent.mapsdk.internal.en$a$a$b r0 = r7.f30782a
                    if (r0 == 0) goto L60
                    com.tencent.mapsdk.internal.en$a$a$b$b r0 = r0.f30789a
                    r2 = 1
                    if (r0 == 0) goto L52
                    com.tencent.mapsdk.internal.en$a$a$b$a r0 = r0.f30793a
                    if (r0 == 0) goto L4d
                    int r3 = r0.f30790a
                    if (r3 <= 0) goto L48
                    com.tencent.mapsdk.internal.el$c$e r3 = r0.f30791b
                    if (r3 == 0) goto L48
                    java.util.List<java.lang.Double> r4 = r3.f30763a
                    if (r4 == 0) goto L32
                    int r4 = r4.size()
                    if (r4 <= 0) goto L32
                    java.util.List<java.lang.Integer> r3 = r3.f30764b
                    if (r3 == 0) goto L32
                    int r3 = r3.size()
                    if (r3 <= 0) goto L32
                    r3 = r2
                    goto L33
                L32:
                    r3 = r1
                L33:
                    if (r3 == 0) goto L48
                    com.tencent.mapsdk.internal.el$c$d r0 = r0.f30792c
                    if (r0 == 0) goto L48
                    double r3 = r0.f30762c
                    r5 = 0
                    int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                    if (r0 < 0) goto L43
                    r0 = r2
                    goto L44
                L43:
                    r0 = r1
                L44:
                    if (r0 == 0) goto L48
                    r0 = r2
                    goto L49
                L48:
                    r0 = r1
                L49:
                    if (r0 == 0) goto L4d
                    r0 = r2
                    goto L4e
                L4d:
                    r0 = r1
                L4e:
                    if (r0 == 0) goto L52
                    r0 = r2
                    goto L53
                L52:
                    r0 = r1
                L53:
                    if (r0 == 0) goto L60
                    com.tencent.mapsdk.internal.en$a$a$a r0 = r7.f30783b
                    if (r0 == 0) goto L60
                    boolean r0 = r0.a()
                    if (r0 == 0) goto L60
                    return r2
                L60:
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.en.a.C0036a.a():boolean");
            }
        }

        @Override // com.tencent.mapsdk.internal.el.a
        public final boolean a() {
            C0036a c0036a;
            return super.a() && ef.Gradient.a(this.f30731b) && (c0036a = this.f30781a) != null && c0036a.a();
        }
    }

    @Override // com.tencent.mapsdk.internal.el
    public final int a() {
        if (c()) {
            return this.f30780a.f30732c.f30733a;
        }
        return 0;
    }

    @Override // com.tencent.mapsdk.internal.el
    public final int b() {
        if (c()) {
            return this.f30780a.f30781a.f30751c;
        }
        return 0;
    }

    @Override // com.tencent.mapsdk.internal.el
    public final boolean c() {
        a aVar;
        return super.c() && (aVar = this.f30780a) != null && aVar.a();
    }
}
