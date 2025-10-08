package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.annotation.Json;
import com.tencent.mapsdk.shell.events.ReportEvent;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes11.dex */
public final class hb extends hh {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "loadSuccess")
    private boolean f31153a;

    /* renamed from: b, reason: collision with root package name */
    @Json(name = "loadSuccessTime")
    private long f31154b;

    /* renamed from: c, reason: collision with root package name */
    @Json(name = "firstLoadTime")
    private long f31155c;

    /* renamed from: d, reason: collision with root package name */
    @Json(name = "configUpdate")
    private b f31156d;

    /* renamed from: e, reason: collision with root package name */
    @Json(name = "tileErrors")
    private Set<e> f31157e;

    /* renamed from: f, reason: collision with root package name */
    @Json(name = "configError")
    private a f31158f;

    public static class a extends hh {

        /* renamed from: a, reason: collision with root package name */
        @Json(name = "failUpdates")
        Set<c> f31159a;

        /* renamed from: b, reason: collision with root package name */
        @Json(name = "missFiles")
        Set<d> f31160b;

        public a() {
        }

        public a(long j16) {
            super(j16);
        }
    }

    public static class b extends hh {

        /* renamed from: a, reason: collision with root package name */
        @Json(name = oa.b.SUCCESS)
        boolean f31161a;

        /* renamed from: b, reason: collision with root package name */
        @Json(name = "loadBeginTime")
        long f31162b;

        public b() {
            this.f31161a = false;
            this.f31162b = 0L;
        }

        public b(long j16) {
            super(j16);
            this.f31161a = false;
            this.f31162b = 0L;
        }
    }

    public static class c extends hh {

        /* renamed from: a, reason: collision with root package name */
        @Json(name = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)
        public String f31163a;

        /* renamed from: b, reason: collision with root package name */
        @Json(name = "time")
        public long f31164b;

        /* renamed from: c, reason: collision with root package name */
        @Json(name = "expectMd5")
        public String f31165c;

        /* renamed from: d, reason: collision with root package name */
        @Json(name = "actualMd5")
        public String f31166d;

        /* renamed from: e, reason: collision with root package name */
        @Json(name = "localVer")
        public int f31167e;

        /* renamed from: f, reason: collision with root package name */
        @Json(name = "netError")
        public int f31168f;

        public c() {
            this(0L);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof c) {
                return hr.a(this.f31163a, ((c) obj).f31163a);
            }
            return false;
        }

        public final int hashCode() {
            String str = this.f31163a;
            return str == null ? super.hashCode() : str.hashCode();
        }

        public c(long j16) {
            super(j16);
        }
    }

    public static class d extends hh {

        /* renamed from: a, reason: collision with root package name */
        @Json(name = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)
        String f31169a;

        /* renamed from: b, reason: collision with root package name */
        @Json(name = "time")
        long f31170b;

        public d() {
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof d) {
                return hr.a(this.f31169a, ((d) obj).f31169a);
            }
            return false;
        }

        public final int hashCode() {
            String str = this.f31169a;
            return str == null ? super.hashCode() : str.hashCode();
        }

        public d(long j16) {
            super(j16);
        }
    }

    public static class e extends hh {

        /* renamed from: a, reason: collision with root package name */
        @Json(name = "time")
        long f31171a;

        /* renamed from: b, reason: collision with root package name */
        @Json(name = "tid")
        String f31172b;

        /* renamed from: c, reason: collision with root package name */
        @Json(name = "netError")
        int f31173c;

        public e() {
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof e) {
                return hr.a(this.f31172b, ((e) obj).f31172b);
            }
            return false;
        }

        public final int hashCode() {
            String str = this.f31172b;
            return str == null ? super.hashCode() : str.hashCode();
        }

        public e(long j16) {
            super(j16);
        }
    }

    public hb() {
        this.f31153a = false;
        this.f31154b = 0L;
        this.f31155c = 0L;
    }

    public final void a(boolean z16, long j16) {
        this.f31153a = z16;
        if (this.f31155c > 0) {
            this.f31154b = j16 - this.f31204g;
        } else {
            this.f31155c = j16 - this.f31204g;
        }
        this.f31154b = j16;
        HashMap map = new HashMap();
        map.put(oa.b.SUCCESS, String.valueOf(z16));
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f31204g);
        map.put("startTime", sb6.toString());
        map.put("endTime", String.valueOf(j16));
        StringBuilder sb7 = new StringBuilder();
        sb7.append(this.f31154b);
        map.put("duration", sb7.toString());
        StringBuilder sb8 = new StringBuilder();
        sb8.append(this.f31155c);
        map.put("firstDuration", sb8.toString());
        u.a();
        new ReportEvent("mapload", map);
    }

    public final void b(boolean z16, long j16) {
        b bVar = new b(t());
        this.f31156d = bVar;
        bVar.f31161a = z16;
        long j17 = this.f31204g;
        if (j16 - j17 > 0) {
            bVar.f31162b = j16 - j17;
        }
    }

    public hb(long j16) {
        super(j16);
        this.f31153a = false;
        this.f31154b = 0L;
        this.f31155c = 0L;
    }

    public final void a(long j16, String str, int i16) {
        if (this.f31157e == null) {
            this.f31157e = new CopyOnWriteArraySet();
        }
        if (this.f31157e.size() > 9) {
            return;
        }
        e eVar = new e(j16);
        eVar.f31171a = j16 - this.f31204g;
        eVar.f31172b = str;
        eVar.f31173c = i16;
        this.f31157e.add(eVar);
        HashMap map = new HashMap();
        map.put("tid", str);
        map.put("netError", String.valueOf(i16));
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f31204g);
        map.put("startTime", sb6.toString());
        map.put("endTime", String.valueOf(j16));
        u.a();
        new ReportEvent("mapload-tile", map);
    }

    public final void a(c cVar) {
        if (this.f31158f == null) {
            this.f31158f = new a(t());
        }
        a aVar = this.f31158f;
        if (aVar.f31159a == null) {
            aVar.f31159a = new CopyOnWriteArraySet();
        }
        if (this.f31158f.f31159a.size() > 9) {
            return;
        }
        this.f31158f.f31159a.add(cVar);
        HashMap map = new HashMap();
        map.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, cVar.f31163a);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(cVar.f31167e);
        map.put("localVer", sb6.toString());
        StringBuilder sb7 = new StringBuilder();
        sb7.append(cVar.f31168f);
        map.put("netError", sb7.toString());
        map.put("expectMd5", cVar.f31165c);
        map.put("actualMd5", cVar.f31166d);
        StringBuilder sb8 = new StringBuilder();
        sb8.append(this.f31204g);
        map.put("startTime", sb8.toString());
        StringBuilder sb9 = new StringBuilder();
        sb9.append(this.f31204g);
        sb9.append(cVar.f31164b);
        map.put("endTime", sb9.toString());
        u.a();
        new ReportEvent("mapload-configfile", map);
    }

    public final void a(long j16, String str) {
        if (this.f31158f == null) {
            this.f31158f = new a(t());
        }
        a aVar = this.f31158f;
        if (aVar.f31160b == null) {
            aVar.f31160b = new CopyOnWriteArraySet();
        }
        if (this.f31158f.f31160b.size() > 9) {
            return;
        }
        d dVar = new d(this.f31204g);
        dVar.f31170b = j16 - this.f31204g;
        dVar.f31169a = str;
        this.f31158f.f31160b.add(dVar);
        HashMap map = new HashMap();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f31204g);
        map.put("startTime", sb6.toString());
        map.put("endTime", String.valueOf(j16));
        u.a();
        new ReportEvent("mapload-missfile", map);
    }
}
