package com.tencent.maas.speech;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes12.dex */
public class MJILinkAppRequest {

    /* renamed from: a, reason: collision with root package name */
    public int f29992a;

    /* renamed from: b, reason: collision with root package name */
    public int f29993b;

    /* renamed from: c, reason: collision with root package name */
    public String f29994c;

    /* renamed from: d, reason: collision with root package name */
    public int f29995d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f29996e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f29997f;

    /* renamed from: g, reason: collision with root package name */
    public a f29998g;

    /* renamed from: h, reason: collision with root package name */
    public final HashSet f29999h = new HashSet();

    public int getCommandID() {
        return this.f29992a;
    }

    public boolean getLimitFlow() {
        return this.f29996e;
    }

    public boolean getLimitFrequency() {
        return this.f29997f;
    }

    public int getNetType() {
        return this.f29998g.f30003d;
    }

    public int getRetryCount() {
        return this.f29995d;
    }

    public int getTimeoutMillis() {
        return this.f29993b;
    }

    public String getURL() {
        return this.f29994c;
    }

    public boolean hasSet(String str) {
        Iterator it = this.f29999h.iterator();
        while (it.hasNext()) {
            if (Objects.equals((String) it.next(), str)) {
                return true;
            }
        }
        return false;
    }
}
