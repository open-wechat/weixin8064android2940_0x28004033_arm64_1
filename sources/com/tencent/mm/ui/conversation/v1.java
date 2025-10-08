package com.tencent.mm.ui.conversation;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class v1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f195248d;

    public v1(List list) {
        this.f195248d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.f195248d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }
}
