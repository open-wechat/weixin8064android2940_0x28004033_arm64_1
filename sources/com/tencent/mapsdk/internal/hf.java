package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.annotation.Json;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class hf extends hh {

    /* renamed from: a, reason: collision with root package name */
    private static final String f31178a = "PromoteImageRecord";

    /* renamed from: b, reason: collision with root package name */
    @Json(name = "promote_images")
    private List<a> f31179b;

    public static class a extends hh {

        /* renamed from: a, reason: collision with root package name */
        @Json(name = "image_id")
        String f31180a;

        /* renamed from: b, reason: collision with root package name */
        @Json(name = "showCount")
        int f31181b;

        public a() {
        }

        public static /* synthetic */ int a(a aVar) {
            int i16 = aVar.f31181b;
            aVar.f31181b = i16 + 1;
            return i16;
        }

        public a(long j16) {
            super(j16);
        }
    }

    public hf() {
    }

    public final void a(String str) {
        boolean z16;
        if (this.f31179b == null) {
            this.f31179b = new ArrayList();
        }
        Iterator<a> it = this.f31179b.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            a next = it.next();
            if (next.f31180a.equals(str)) {
                a.a(next);
                LogUtil.b(f31178a, "statisticData promoteRecord[" + str + "]... showInc:" + next.f31181b);
                z16 = true;
                break;
            }
        }
        if (z16) {
            return;
        }
        a aVar = new a(System.currentTimeMillis());
        aVar.f31180a = str;
        a.a(aVar);
        LogUtil.b(f31178a, "statisticData promoteRecord[" + str + "]... showInc:" + aVar.f31181b);
        this.f31179b.add(aVar);
    }

    public hf(long j16) {
        super(j16);
    }
}
