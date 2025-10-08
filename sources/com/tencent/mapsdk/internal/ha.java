package com.tencent.mapsdk.internal;

import android.text.TextUtils;
import com.tencent.map.tools.json.annotation.Json;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class ha extends hh {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "ubs")
    public b f31145a;

    /* renamed from: b, reason: collision with root package name */
    @Json(name = "ubds")
    private List<a> f31146b;

    /* renamed from: c, reason: collision with root package name */
    private long f31147c;

    public static class a extends hh {

        /* renamed from: a, reason: collision with root package name */
        @Json(name = "buildingId")
        String f31148a;

        /* renamed from: b, reason: collision with root package name */
        @Json(name = "showCount")
        private int f31149b;

        /* renamed from: c, reason: collision with root package name */
        @Json(name = "buttonClickCount")
        private int f31150c;

        /* renamed from: d, reason: collision with root package name */
        @Json(name = "buttonShowCount")
        private int f31151d;

        public a() {
            this.f31148a = "";
            this.f31149b = 0;
            this.f31150c = 0;
            this.f31151d = 0;
        }

        public final int b() {
            int i16 = this.f31150c + 1;
            this.f31150c = i16;
            return i16;
        }

        public final int c() {
            int i16 = this.f31151d + 1;
            this.f31151d = i16;
            return i16;
        }

        public final int a() {
            int i16 = this.f31149b + 1;
            this.f31149b = i16;
            return i16;
        }

        public a(String str, long j16) {
            super(j16);
            this.f31149b = 0;
            this.f31150c = 0;
            this.f31151d = 0;
            this.f31148a = str;
        }
    }

    public ha() {
    }

    private long a() {
        return this.f31147c;
    }

    private b b() {
        return this.f31145a;
    }

    public static class b extends hh {

        /* renamed from: a, reason: collision with root package name */
        @Json(name = "showCount")
        private int f31152a;

        public b() {
            this.f31152a = 0;
        }

        public final int a() {
            int i16 = this.f31152a + 1;
            this.f31152a = i16;
            return i16;
        }

        public b(long j16) {
            super(j16);
            this.f31152a = 0;
        }
    }

    public ha(long j16, long j17) {
        super(j16);
        this.f31147c = j17;
        this.f31145a = new b(j16);
        this.f31146b = new ArrayList();
    }

    public final a a(String str) {
        for (a aVar : this.f31146b) {
            if (!TextUtils.isEmpty(aVar.f31148a) && aVar.f31148a.equals(str)) {
                return aVar;
            }
        }
        a aVar2 = new a(str, System.currentTimeMillis() - this.f31147c);
        this.f31146b.add(aVar2);
        return aVar2;
    }
}
