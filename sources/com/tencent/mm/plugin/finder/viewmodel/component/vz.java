package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.autogen.events.FinderContinueWatchEvent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class vz extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderContinueWatchEvent f128140d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c00 f128141e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz(FinderContinueWatchEvent finderContinueWatchEvent, c00 c00Var) {
        super(0);
        this.f128140d = finderContinueWatchEvent;
        this.f128141e = c00Var;
    }

    @Override // di5.a
    public Object invoke() {
        FinderContinueWatchEvent finderContinueWatchEvent = this.f128140d;
        if (finderContinueWatchEvent.f51615g.f214727a == 1) {
            Iterator it = this.f128141e.f125917g.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                }
                Long lA = ((sf2.j0) it.next()).a();
                if (lA != null && lA.longValue() == finderContinueWatchEvent.f51615g.f214728b) {
                    break;
                }
                i16++;
            }
            cl2.r rVar = cl2.r.f24726a;
            long j16 = this.f128140d.f51615g.f214728b;
            synchronized (rVar) {
                ah0.v.b0(cl2.r.f24727b, new cl2.q(j16));
            }
            if (i16 != -1) {
                this.f128141e.f125917g.remove(i16);
                WxRecyclerAdapter wxRecyclerAdapter = this.f128141e.f125918h;
                if (wxRecyclerAdapter == null) {
                    kotlin.jvm.internal.o.o("continueWatchAdapter");
                    throw null;
                }
                wxRecyclerAdapter.notifyItemRemoved(i16);
                this.f128141e.B3();
            }
        }
        return oh5.f0.f319900a;
    }
}
