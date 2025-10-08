package com.tencent.mm.plugin.finder.feed;

import java.util.ArrayList;
import java.util.Iterator;
import wq4.fx4;
import wq4.yw4;
import wq4.zw5;

/* loaded from: classes2.dex */
public final class um implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ an f104981d;

    public um(an anVar) {
        this.f104981d = anVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fx4 fx4Var;
        yw4 yw4Var;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f104981d.u().f103191e.getDataListJustForAdapter().iterator();
        while (true) {
            String str = null;
            if (!it.hasNext()) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPoiRelateUIContract", "[handleComplete], " + arrayList, null);
                ((rd5.t0) rd5.t0.f344539d).B(new tm(arrayList, this.f104981d));
                return;
            }
            sf2.j5 j5Var = (sf2.j5) it.next();
            if (j5Var instanceof sf2.j4) {
                sf2.j4 j4Var = (sf2.j4) j5Var;
                if (j4Var.f355428e) {
                    zw5 zw5Var = (zw5) j4Var.f355427d.getCustom(0);
                    if (zw5Var != null && (fx4Var = zw5Var.f416444d) != null && (yw4Var = fx4Var.f399475d) != null) {
                        str = yw4Var.f415575d;
                    }
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
            }
        }
    }
}
