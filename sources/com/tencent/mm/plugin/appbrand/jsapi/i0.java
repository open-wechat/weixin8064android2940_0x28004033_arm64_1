package com.tencent.mm.plugin.appbrand.jsapi;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final Map f76510a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final String f76511b;

    /* renamed from: c, reason: collision with root package name */
    public final f51.d f76512c;

    public i0(String str, Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            this.f76511b = str;
        } else {
            this.f76511b = String.format(str, objArr);
        }
    }

    public i0 a(Map map) {
        if (map != null) {
            this.f76510a.putAll(map);
        }
        return this;
    }

    public i0(f51.d dVar, Object... objArr) {
        this.f76512c = dVar;
        this.f76511b = dVar.f225938b;
    }
}
