package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import android.os.Bundle;
import com.tencent.mm.autogen.events.OnEnterFinderFullscreenEvent;
import com.tencent.mm.autogen.events.OnExitFinderFullscreenEvent;
import com.tencent.mm.plugin.webview.model.k0;
import com.tencent.mm.plugin.webview.model.l0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.om;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.st2;

/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f176795a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f176796b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f176797c = new ArrayList();

    public void a(l0 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        ArrayList arrayList = f176797c;
        synchronized (arrayList) {
            arrayList.size();
            arrayList.add(listener);
        }
    }

    public void b(Bundle data) {
        kotlin.jvm.internal.o.g(data, "data");
        ArrayList arrayList = f176796b;
        synchronized (arrayList) {
            arrayList.size();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((k0) it.next()).a(data);
            }
        }
    }

    public void c(int i16, Bundle bundle) {
        ArrayList arrayList = f176797c;
        synchronized (arrayList) {
            arrayList.size();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((l0) it.next()).a(i16, bundle);
            }
        }
    }

    public void d(int i16, IEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        byte[] byteArray = null;
        if (i16 != 2 || !(event instanceof OnExitFinderFullscreenEvent)) {
            if (i16 == 1 && (event instanceof OnEnterFinderFullscreenEvent)) {
                c(i16, null);
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        om omVar = ((OnExitFinderFullscreenEvent) event).f51915g;
        bundle.putString("status", omVar.f213774a);
        bundle.putFloat("playbackTime", omVar.f213775b);
        bundle.putFloat("playbackRate", omVar.f213777d);
        bundle.putBoolean("isPause", omVar.f213776c);
        omVar.getClass();
        bundle.putBoolean("showBarrage", false);
        try {
            st2 st2Var = ((OnExitFinderFullscreenEvent) event).f51915g.f213778e;
            if (st2Var != null) {
                byteArray = st2Var.toByteArray();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.FinderFeedInfoUpdateEventManager", e16, "FinderVideoInfoForMp.toByteArray exception", new Object[0]);
        }
        if (byteArray != null) {
            bundle.putByteArray("videoInfoForMp", byteArray);
        }
        c(i16, bundle);
    }
}
