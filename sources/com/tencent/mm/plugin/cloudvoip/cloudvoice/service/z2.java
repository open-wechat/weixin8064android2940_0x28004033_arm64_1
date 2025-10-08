package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class z2 {

    /* renamed from: b, reason: collision with root package name */
    public static z2 f90735b;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f90736a = new LinkedList();

    public static z2 a() {
        if (f90735b == null) {
            synchronized (z2.class) {
                if (f90735b == null) {
                    f90735b = new z2();
                }
            }
        }
        return f90735b;
    }
}
