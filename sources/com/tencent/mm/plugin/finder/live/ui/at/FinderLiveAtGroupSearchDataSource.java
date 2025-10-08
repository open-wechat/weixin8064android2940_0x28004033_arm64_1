package com.tencent.mm.plugin.finder.live.ui.at;

import androidx.lifecycle.l0;
import androidx.lifecycle.x;
import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.q3;
import es2.z;
import kotlin.Metadata;
import nt0.w1;
import pb3.v0;
import zk5.k0;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\nB\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0004\b\b\u0010\tJ\b\u0010\u0006\u001a\u00020\u0005H\u0007\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/ui/at/FinderLiveAtGroupSearchDataSource;", "Lqb3/b;", "Lcom/tencent/mm/plugin/finder/ui/at/s;", "", "Landroidx/lifecycle/x;", "Loh5/f0;", "destroy", "chatroom", "<init>", "(Ljava/lang/String;)V", "com/tencent/mm/plugin/finder/live/ui/at/h", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveAtGroupSearchDataSource extends qb3.b implements x {

    /* renamed from: d */
    public final String f109342d;

    /* renamed from: e */
    public final oh5.g f109343e;

    /* renamed from: f */
    public fs2.c f109344f;

    public FinderLiveAtGroupSearchDataSource(String chatroom) {
        kotlin.jvm.internal.o.g(chatroom, "chatroom");
        this.f109342d = chatroom;
        this.f109343e = oh5.h.a(i.f109358d);
    }

    @Override // qb3.b
    public kotlinx.coroutines.flow.j d(us4.i scope, v0 dataRequest) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(dataRequest, "dataRequest");
        k0 k0Var = new k0();
        fs2.t tVar = new fs2.t();
        tVar.f233112d = this.f109342d;
        tVar.f233111c = (String) dataRequest.f326491e;
        tVar.f233110b = 12;
        tVar.f233122n = (q3) ((oh5.n) this.f109343e).getValue();
        tVar.f233121m = new h(this, dataRequest, k0Var);
        tVar.f233118j.add(w1.s());
        if (this.f109344f != null) {
            ((d0) ((z) n0.c(z.class))).ma(this.f109344f);
        }
        this.f109344f = ((d0) ((z) n0.c(z.class))).ob(2, tVar);
        return new kotlinx.coroutines.flow.r(k0Var);
    }

    @l0(androidx.lifecycle.m.ON_DESTROY)
    public final void destroy() {
        if (this.f109344f != null) {
            ((d0) ((z) n0.c(z.class))).ma(this.f109344f);
        }
        this.f109344f = null;
    }

    @Override // qb3.b
    public void e() {
        if (this.f109344f != null) {
            ((d0) ((z) n0.c(z.class))).ma(this.f109344f);
        }
    }
}
