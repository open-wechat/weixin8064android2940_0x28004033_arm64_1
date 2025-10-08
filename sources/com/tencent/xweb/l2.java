package com.tencent.xweb;

import gg5.w3;
import java.nio.ByteBuffer;

/* loaded from: classes6.dex */
public class l2 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f204314a;

    /* renamed from: b, reason: collision with root package name */
    public gg5.j0 f204315b;

    /* renamed from: c, reason: collision with root package name */
    public gg5.j0 f204316c;

    /* renamed from: d, reason: collision with root package name */
    public gg5.j0 f204317d;

    /* renamed from: e, reason: collision with root package name */
    public gg5.j0 f204318e;

    public l2(Object obj) {
        this.f204314a = obj;
    }

    public ByteBuffer a() {
        if (this.f204317d == null) {
            this.f204317d = new gg5.j0(this.f204314a, "getBuffer", new Class[0]);
        }
        try {
            return (ByteBuffer) this.f204317d.b(new Object[0]);
        } catch (Exception e16) {
            w3.c("XWebGetImageFromDiskCacheResult", "getBuffer invoke failed, error: " + e16);
            return null;
        }
    }

    public int b() {
        if (this.f204315b == null) {
            this.f204315b = new gg5.j0(this.f204314a, "getErrorCode", new Class[0]);
        }
        try {
            return ((Integer) this.f204315b.b(new Object[0])).intValue();
        } catch (Exception e16) {
            w3.c("XWebGetImageFromDiskCacheResult", "getErrorCode invoke failed, error: " + e16);
            return -2;
        }
    }

    public String c() {
        if (this.f204316c == null) {
            this.f204316c = new gg5.j0(this.f204314a, "getUrl", new Class[0]);
        }
        try {
            return (String) this.f204316c.b(new Object[0]);
        } catch (Exception e16) {
            w3.c("XWebGetImageFromDiskCacheResult", "getUrl invoke failed, error: " + e16);
            return null;
        }
    }

    public void d() {
        if (this.f204318e == null) {
            this.f204318e = new gg5.j0(this.f204314a, "release", new Class[0]);
        }
        try {
            this.f204318e.b(new Object[0]);
        } catch (Exception e16) {
            w3.c("XWebGetImageFromDiskCacheResult", "release invoke failed, error: " + e16);
        }
    }
}
