package com.tencent.mm.plugin.finder.activity.uic;

import androidx.fragment.app.Fragment;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import dl.ka;
import java.util.ArrayList;
import java.util.Iterator;
import sf2.j5;

/* loaded from: classes2.dex */
public final class r1 extends hi2.o {

    /* renamed from: q */
    public final /* synthetic */ u1 f96455q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(u1 u1Var, hi2.a1 a1Var, Fragment fragment, int i16) {
        super(a1Var, fragment, null, i16, 4, null);
        this.f96455q = u1Var;
    }

    @Override // hi2.o
    public void d(FeedUpdateEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        u1 u1Var = this.f96455q;
        if (u1Var.O3() == 2) {
            ka kaVar = event.f51600g;
            if (kaVar.f213390b == 4) {
                hi2.a1 a1Var = u1Var.f96464p;
                if (a1Var == null) {
                    kotlin.jvm.internal.o.o("newLoader");
                    throw null;
                }
                Iterator it = ((ArrayList) a1Var.f261755d).iterator();
                int i16 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i16 = -1;
                        break;
                    }
                    j5 j5Var = (j5) it.next();
                    if ((j5Var instanceof BaseFinderFeed) && ((BaseFinderFeed) j5Var).getFeedObject().getId() == kaVar.f213389a) {
                        break;
                    } else {
                        i16++;
                    }
                }
                if (i16 != -1) {
                    hi2.o.g(this, i16, 1, new oh5.l(3, 1), null, 8, null);
                }
            }
        }
    }
}
