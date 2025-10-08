package com.tencent.mm.plugin.wepkg.event;

import android.os.Parcelable;
import bv4.n0;
import com.tencent.mm.ipcinvoker.wx_extension.j0;
import com.tencent.mm.ipcinvoker.wx_extension.service.ToolsProcessIPCService;
import com.tencent.mm.sdk.platformtools.a3;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import z30.k;

/* loaded from: classes6.dex */
public abstract class h {

    /* renamed from: a */
    public static final ConcurrentLinkedQueue f178116a = new ConcurrentLinkedQueue();

    public static void a(Parcelable parcelable, f fVar) {
        if (a3.q()) {
            Iterator it = f178116a.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference.get() != null) {
                    ((c) weakReference.get()).a(parcelable);
                }
            }
        }
        j0 j0Var = (j0) n0.c(j0.class);
        e eVar = new e(fVar);
        ((k) j0Var).getClass();
        ToolsProcessIPCService.a(parcelable, g.class, eVar);
    }

    public static void b(c cVar) {
        ConcurrentLinkedQueue concurrentLinkedQueue = f178116a;
        Iterator it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference.get() == cVar) {
                concurrentLinkedQueue.remove(weakReference);
            }
        }
    }
}
