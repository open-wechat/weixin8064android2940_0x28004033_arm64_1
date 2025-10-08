package com.tencent.mm.plugin.finder.view;

import java.util.Iterator;
import wq4.qs3;

/* loaded from: classes.dex */
public final class em extends ki implements pm {

    /* renamed from: d, reason: collision with root package name */
    public final di5.p f124131d;

    /* renamed from: e, reason: collision with root package name */
    public final wm f124132e;

    /* renamed from: f, reason: collision with root package name */
    public final om f124133f;

    /* renamed from: g, reason: collision with root package name */
    public final am f124134g;

    public em(di5.p selectListener) {
        kotlin.jvm.internal.o.g(selectListener, "selectListener");
        this.f124131d = selectListener;
        this.f124132e = new wm(this);
        this.f124133f = new om(this);
        this.f124134g = new am();
    }

    public void d(int i16) {
        Object obj = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameTeamConditionBottomSheet", "selectValue " + i16, null);
        Iterator it = this.f124503c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            boolean z16 = true;
            if (((qs3) ((gi) next).f124252d).getInteger(1) != 7) {
                z16 = false;
            }
            if (z16) {
                obj = next;
                break;
            }
        }
        gi giVar = (gi) obj;
        if (giVar != null) {
            this.f124131d.invoke(giVar.f124252d, Integer.valueOf(i16));
        }
        b().o();
    }
}
