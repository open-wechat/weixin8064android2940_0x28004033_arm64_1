package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.annotation.Json;
import gl.d4;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class gu extends hh {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "styles")
    private List<a> f31124a;

    public gu() {
        this.f31124a = new ArrayList();
    }

    public final int a(int i16) {
        for (a aVar : this.f31124a) {
            if (aVar.f31125a == i16) {
                int i17 = aVar.f31126b + 1;
                aVar.f31126b = i17;
                return i17;
            }
        }
        this.f31124a.add(new a(this.f31204g, i16));
        return 1;
    }

    public static class a extends hh {

        /* renamed from: a, reason: collision with root package name */
        @Json(name = d4.COL_ID)
        int f31125a;

        /* renamed from: b, reason: collision with root package name */
        @Json(name = "showCount")
        int f31126b;

        public a() {
            this.f31125a = 0;
            this.f31126b = 0;
        }

        private static /* synthetic */ int b(a aVar) {
            int i16 = aVar.f31126b + 1;
            aVar.f31126b = i16;
            return i16;
        }

        public a(long j16, int i16) {
            super(j16);
            this.f31125a = i16;
            this.f31126b = 1;
        }
    }

    public gu(long j16) {
        super(j16);
        this.f31124a = new ArrayList();
    }
}
