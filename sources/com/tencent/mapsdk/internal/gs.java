package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.annotation.Json;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class gs extends hh {

    /* renamed from: a, reason: collision with root package name */
    public final Map<String, a> f31117a;

    /* renamed from: b, reason: collision with root package name */
    @Json(name = "ct")
    private int f31118b;

    /* renamed from: c, reason: collision with root package name */
    @Json(name = "fails")
    private final List<a> f31119c;

    public static class a extends hh {

        /* renamed from: a, reason: collision with root package name */
        @Json(name = "rt")
        public int f31120a;

        /* renamed from: b, reason: collision with root package name */
        @Json(name = "err")
        public int f31121b;

        /* renamed from: c, reason: collision with root package name */
        @Json(name = "msg")
        public String f31122c;

        public a() {
            super(System.currentTimeMillis());
            this.f31120a = 0;
            this.f31121b = 0;
        }

        private static /* synthetic */ int a(a aVar) {
            int i16 = aVar.f31120a;
            aVar.f31120a = i16 + 1;
            return i16;
        }
    }

    public gs() {
        this.f31118b = 0;
        this.f31117a = new HashMap();
        this.f31119c = new ArrayList();
    }

    private boolean b() {
        return !this.f31119c.isEmpty();
    }

    private List<a> c() {
        return this.f31119c;
    }

    public final void a() {
        this.f31118b++;
    }

    private int a(int i16, String str) {
        String str2 = i16 + str;
        a aVar = this.f31117a.get(str2);
        if (aVar == null) {
            aVar = new a();
            this.f31117a.put(str2, aVar);
        }
        aVar.f31121b = i16;
        aVar.f31122c = str;
        int i17 = aVar.f31120a + 1;
        aVar.f31120a = i17;
        return i17;
    }

    public gs(long j16) {
        super(j16);
        this.f31118b = 0;
        this.f31117a = new HashMap();
        this.f31119c = new ArrayList();
    }
}
