package fk;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public final class j0 implements s {

    /* renamed from: a, reason: collision with root package name */
    public final Map f230014a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f230015b = new AtomicInteger(0);

    public k0 a(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareBufferTracerManager", "getBuffer[" + i16 + ']', null);
        return (k0) ((HashMap) this.f230014a).get(Integer.valueOf(i16));
    }

    public void b(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareBufferTracerManager", "untrace[" + i16 + ']', null);
        ((HashMap) this.f230014a).remove(Integer.valueOf(i16));
    }
}
