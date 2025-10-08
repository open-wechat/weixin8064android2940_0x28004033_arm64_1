package com.tencent.mm.plugin.appbrand.skyline.nativeview;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;

/* loaded from: classes8.dex */
public final class s implements ga1.f {

    /* renamed from: d, reason: collision with root package name */
    public final String f83749d;

    /* renamed from: e, reason: collision with root package name */
    public final int f83750e;

    public s(String targetProcessName, int i16) {
        kotlin.jvm.internal.o.g(targetProcessName, "targetProcessName");
        this.f83749d = targetProcessName;
        this.f83750e = i16;
    }

    @Override // ga1.f
    public void a(int i16, String event, String params) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(params, "params");
        m2.j("SkylineNativeViewHandlerClient", "onNativeViewEvent viewId:" + i16 + " event:" + event + " params:" + params, null);
        Bundle bundle = new Bundle();
        bundle.putInt(d4.COL_ID, this.f83750e);
        bundle.putInt("viewId", i16);
        bundle.putString("event", event);
        bundle.putString("params", params);
        com.tencent.mm.ipcinvoker.d0.d(this.f83749d, bundle, m.f83725d.getClass(), n.f83727d);
    }

    @Override // ga1.f
    public void e(String event, String data) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
    }

    @Override // ga1.f
    public void k() {
        Bundle bundle = new Bundle();
        bundle.putInt(d4.COL_ID, this.f83750e);
        com.tencent.mm.ipcinvoker.d0.d(this.f83749d, bundle, o.f83733d.getClass(), p.f83735d);
    }

    @Override // ga1.f
    public void m() {
        Bundle bundle = new Bundle();
        bundle.putInt(d4.COL_ID, this.f83750e);
        com.tencent.mm.ipcinvoker.d0.d(this.f83749d, bundle, q.f83737d.getClass(), r.f83744d);
    }
}
