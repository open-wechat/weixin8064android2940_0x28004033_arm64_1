package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.List;

/* loaded from: classes2.dex */
public final class x8 extends y42.a1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ od f99229c;

    public x8(od odVar) {
        this.f99229c = odVar;
    }

    @Override // y42.y0
    public void a(int i16, List list) {
        BaseFinderFeed baseFinderFeed;
        kotlin.jvm.internal.o.g(list, "list");
        c75.s0 s0Var = this.f429477a;
        if (s0Var != null) {
            boolean zIsEmpty = list.isEmpty();
            od odVar = this.f99229c;
            if (zIsEmpty) {
                odVar.E = true;
            } else {
                odVar.t(s0Var);
                if (i16 == 5 && (!list.isEmpty())) {
                    odVar.E = true;
                }
            }
            if (!odVar.E || (baseFinderFeed = this.f429478b) == null) {
                return;
            }
            odVar.G0(s0Var, baseFinderFeed);
        }
    }

    @Override // y42.y0
    public int b(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        return this.f99229c.L(holder);
    }

    @Override // y42.y0
    public com.tencent.mm.plugin.finder.feed.j8 c() {
        return this.f99229c.f98484f;
    }
}
