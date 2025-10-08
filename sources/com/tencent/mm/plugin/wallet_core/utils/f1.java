package com.tencent.mm.plugin.wallet_core.utils;

import com.tencent.mm.storage.i8;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class f1 extends de5.n {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f170857d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f170858e;

    public f1(List list, d1 d1Var) {
        this.f170857d = list;
        this.f170858e = d1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.f170857d.iterator();
        while (it.hasNext()) {
            h1.a(h1.f170868a, (i8) it.next(), this.f170858e);
        }
    }
}
