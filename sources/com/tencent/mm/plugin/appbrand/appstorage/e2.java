package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class e2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f71757a;

    /* renamed from: b, reason: collision with root package name */
    public final String f71758b;

    /* renamed from: c, reason: collision with root package name */
    public final String f71759c;

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.jsapi.l f71760d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.jsruntime.v f71761e;

    /* renamed from: f, reason: collision with root package name */
    public final s0 f71762f;

    /* renamed from: g, reason: collision with root package name */
    public final Collection f71763g;

    /* renamed from: h, reason: collision with root package name */
    public final Map f71764h = new ConcurrentHashMap();

    static {
        new b2();
    }

    public e2(String str, String str2, String str3, s0 s0Var) {
        this.f71757a = new r6(z7.a(str)).o() + "/";
        this.f71758b = str2;
        this.f71759c = str3;
        this.f71762f = s0Var;
        LinkedList linkedList = new LinkedList();
        linkedList.add(new d2(this, null));
        this.f71763g = Collections.unmodifiableCollection(linkedList);
    }

    public ByteBuffer a(String str) {
        if (this.f71761e == null) {
            if (this.f71760d == null) {
                s0 s0Var = this.f71762f;
                if (s0Var != null) {
                    this.f71760d = ((com.tencent.mm.plugin.appbrand.jsapi.file.e2) s0Var).f76276a.g0();
                }
                if (this.f71760d == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.LuggageBlobFileObjectManager", "service is null", null);
                    return null;
                }
            }
            this.f71761e = (com.tencent.mm.plugin.appbrand.jsruntime.v) this.f71760d.getJsRuntime().r0(com.tencent.mm.plugin.appbrand.jsruntime.v.class);
        }
        com.tencent.mm.plugin.appbrand.jsruntime.v vVar = this.f71761e;
        if (vVar != null && vVar.M() != null) {
            return this.f71761e.M().a(str);
        }
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(this.f71761e == null);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.LuggageBlobFileObjectManager", "getBuffer failed, mBufferAddon == null?: [%b]", objArr);
        return null;
    }
}
