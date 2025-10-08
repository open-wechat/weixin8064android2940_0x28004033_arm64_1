package com.tencent.mm.ui.conversation;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class x1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f195285d;

    public x1(List list) {
        this.f195285d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.f195285d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }
}
