package com.tencent.mm.plugin.gif;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class c implements rj.h {
    public c(d dVar) {
    }

    @Override // rj.h
    public void a(Object obj, Object obj2, Object obj3) {
        b bVar;
        WeakReference weakReference = (WeakReference) obj2;
        if (weakReference == null || (bVar = (b) weakReference.get()) == null || !(bVar instanceof k)) {
            return;
        }
        m2.j("MicroMsg.GIF.MMAnimateDrawableCacheMgr", "recycle bitmap:%s", bVar.toString());
        bVar.b();
    }
}
