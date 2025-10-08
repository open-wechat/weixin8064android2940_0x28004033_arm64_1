package com.tencent.mapsdk.internal;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class lz {

    /* renamed from: a, reason: collision with root package name */
    private List<String> f31842a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private List<String> f31843b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final int f31844c = 300;

    public final synchronized boolean a(String str) {
        if (str != null) {
            if (str.trim().length() != 0) {
                return !this.f31843b.contains(str);
            }
        }
        return false;
    }

    public final synchronized void b(String str) {
        if (str != null) {
            if (str.trim().length() != 0) {
                if (this.f31843b.contains(str)) {
                    this.f31843b.remove(str);
                    this.f31843b.add(str);
                } else if (!this.f31842a.contains(str)) {
                    a(this.f31842a);
                    this.f31842a.add(str);
                } else {
                    a(this.f31843b);
                    this.f31843b.add(str);
                    this.f31842a.remove(str);
                }
            }
        }
    }

    private static void a(List<String> list) {
        if (list != null && list.size() > 300) {
            list.remove(0);
        }
    }

    private synchronized void a() {
        this.f31842a.clear();
        this.f31843b.clear();
    }
}
