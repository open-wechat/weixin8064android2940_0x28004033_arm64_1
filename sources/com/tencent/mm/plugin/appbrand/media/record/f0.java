package com.tencent.mm.plugin.appbrand.media.record;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class f0 {

    /* renamed from: b, reason: collision with root package name */
    public static f0 f80871b;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f80872a = new LinkedList();

    public static f0 a() {
        if (f80871b == null) {
            synchronized (f0.class) {
                if (f80871b == null) {
                    f80871b = new f0();
                }
            }
        }
        return f80871b;
    }
}
