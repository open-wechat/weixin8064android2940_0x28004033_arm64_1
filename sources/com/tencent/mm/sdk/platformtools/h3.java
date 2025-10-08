package com.tencent.mm.sdk.platformtools;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class h3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f182116d;

    public h3(List list) {
        this.f182116d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.f182116d.iterator();
        while (it.hasNext()) {
            com.tencent.mm.vfs.w6.f((String) it.next());
        }
    }
}
