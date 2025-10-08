package com.tencent.mm.plugin.appbrand.debugger;

import com.tencent.mm.autogen.events.ExptChangeEvent;
import com.tencent.mm.sdk.event.IEvent;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public final class g0 extends com.tencent.mm.sdk.event.n {

    /* renamed from: e, reason: collision with root package name */
    public static String f73323e;

    /* renamed from: d, reason: collision with root package name */
    public static final f0 f73322d = new f0(null);

    /* renamed from: f, reason: collision with root package name */
    public static final CopyOnWriteArrayList f73324f = new CopyOnWriteArrayList();

    public g0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ExptChangeEvent event = (ExptChangeEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        f73322d.a();
        return false;
    }
}
