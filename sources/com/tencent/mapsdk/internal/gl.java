package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class gl extends JsonComposer {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "logs")
    List<b> f31030a;

    public static class a extends JsonComposer {

        /* renamed from: a, reason: collision with root package name */
        @Json(name = "type")
        private String f31031a;

        /* renamed from: b, reason: collision with root package name */
        @Json(name = "err")
        private int f31032b;

        /* renamed from: c, reason: collision with root package name */
        @Json(name = "msg")
        private String f31033c;

        /* renamed from: d, reason: collision with root package name */
        @Json(name = "rt")
        private int f31034d;

        /* renamed from: com.tencent.mapsdk.internal.gl$a$a, reason: collision with other inner class name */
        public enum EnumC0040a {
            AUTH;


            /* renamed from: b, reason: collision with root package name */
            final String f31037b;

            EnumC0040a() {
                this.f31037b = str;
            }

            private String a() {
                return this.f31037b;
            }
        }

        public a() {
        }

        public a(EnumC0040a enumC0040a, int i16, String str, int i17) {
            this.f31031a = enumC0040a.f31037b;
            this.f31032b = i16;
            this.f31033c = str;
            this.f31034d = i17;
        }
    }

    public static class b extends JsonComposer {

        /* renamed from: a, reason: collision with root package name */
        @Json(name = "report")
        public a f31038a;

        /* renamed from: b, reason: collision with root package name */
        @Json(name = "key")
        private String f31039b;

        /* renamed from: c, reason: collision with root package name */
        @Json(name = "key2")
        private String f31040c;

        /* renamed from: d, reason: collision with root package name */
        @Json(name = "pid")
        private String f31041d;

        /* renamed from: e, reason: collision with root package name */
        @Json(name = "pid2")
        private String f31042e;

        /* renamed from: f, reason: collision with root package name */
        @Json(name = "hm")
        private String f31043f;

        /* renamed from: g, reason: collision with root package name */
        @Json(name = "suid")
        private String f31044g;

        /* renamed from: h, reason: collision with root package name */
        @Json(name = "os")
        private String f31045h;

        /* renamed from: i, reason: collision with root package name */
        @Json(name = "psv")
        private String f31046i;

        /* renamed from: j, reason: collision with root package name */
        @Json(name = "ver")
        private String f31047j;

        /* renamed from: k, reason: collision with root package name */
        @Json(name = "pf")
        private String f31048k;

        /* renamed from: l, reason: collision with root package name */
        @Json(name = "nt")
        private String f31049l;

        /* renamed from: m, reason: collision with root package name */
        @Json(name = "time")
        private long f31050m;

        public b() {
        }

        public b(b bVar) {
            this.f31039b = bVar.f31039b;
            this.f31040c = bVar.f31040c;
            this.f31041d = bVar.f31041d;
            this.f31042e = bVar.f31042e;
            this.f31043f = bVar.f31043f;
            this.f31044g = bVar.f31044g;
            this.f31045h = bVar.f31045h;
            this.f31046i = bVar.f31046i;
            this.f31047j = bVar.f31047j;
            this.f31048k = bVar.f31048k;
            this.f31049l = bVar.f31049l;
            this.f31050m = System.currentTimeMillis();
        }

        public b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
            this.f31039b = str;
            this.f31040c = str2;
            this.f31041d = str3;
            this.f31042e = str4;
            this.f31043f = str5;
            this.f31044g = str6;
            this.f31045h = str7;
            this.f31046i = str8;
            this.f31047j = str9;
            this.f31048k = str10;
            this.f31049l = str11;
            this.f31050m = System.currentTimeMillis();
        }
    }

    private List<b> a() {
        return this.f31030a;
    }

    private boolean b() {
        List<b> list = this.f31030a;
        if (list != null) {
            return list.isEmpty();
        }
        return true;
    }

    private void c() {
        List<b> list = this.f31030a;
        if (list != null) {
            list.clear();
        }
    }

    public final synchronized void a(List<b> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                if (this.f31030a == null) {
                    this.f31030a = new ArrayList();
                }
                this.f31030a.addAll(list);
            }
        }
    }

    public final synchronized void a(b bVar) {
        if (this.f31030a == null) {
            this.f31030a = new ArrayList();
        }
        this.f31030a.add(bVar);
    }
}
