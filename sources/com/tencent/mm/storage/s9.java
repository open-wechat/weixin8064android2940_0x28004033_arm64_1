package com.tencent.mm.storage;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Future;

/* loaded from: classes10.dex */
public abstract class s9 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f183780a;

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f183781b = new ConcurrentLinkedQueue();

    /* renamed from: c, reason: collision with root package name */
    public static Future f183782c;

    static {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SilentTask", "SilentDBOperationHelper init", null);
        com.tencent.mm.app.x.INSTANCE.b(new p9());
    }
}
