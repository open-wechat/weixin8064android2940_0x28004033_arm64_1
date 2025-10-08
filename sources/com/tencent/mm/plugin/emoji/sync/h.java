package com.tencent.mm.plugin.emoji.sync;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes10.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f92254d;

    /* renamed from: e */
    public final /* synthetic */ k f92255e;

    public h(k kVar, int i16) {
        this.f92255e = kVar;
        this.f92254d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        k kVar = this.f92255e;
        Set set = kVar.f92267i;
        if (set == null || set.size() <= 0) {
            return;
        }
        Iterator it = kVar.f92267i.iterator();
        while (it.hasNext()) {
            ((jq.a) it.next()).b(this.f92254d);
        }
    }
}
