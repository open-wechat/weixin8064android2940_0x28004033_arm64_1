package com.tencent.mm.plugin.ringtone.widget.at;

import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.q3;
import es2.z;
import fs2.c;
import fs2.t;
import km3.q;
import km3.r;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.j;
import nt0.w1;
import oh5.g;
import oh5.h;
import oh5.n;
import pb3.v0;
import q10.s;
import qb3.b;
import us4.i;
import zk5.k0;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\tB\u0007\u00a2\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0006\u001a\u00020\u0005H\u0007\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/ringtone/widget/at/RingtoneAtSomeoneSearchDataSource;", "Lqb3/b;", "Lkm3/p;", "", "Landroidx/lifecycle/x;", "Loh5/f0;", "destroy", "<init>", "()V", "km3/q", "plugin-ringtone_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RingtoneAtSomeoneSearchDataSource extends b implements x {

    /* renamed from: d, reason: collision with root package name */
    public final g f149245d = h.a(r.f291520d);

    /* renamed from: e, reason: collision with root package name */
    public c f149246e;

    @Override // qb3.b
    public j d(i scope, v0 dataRequest) {
        o.g(scope, "scope");
        o.g(dataRequest, "dataRequest");
        k0 k0Var = new k0();
        t tVar = new t();
        tVar.f233111c = (String) dataRequest.f326491e;
        tVar.f233110b = 16;
        ((s) n0.c(s.class)).getClass();
        tVar.f233120l = hs2.b.f264699d;
        tVar.f233115g = new int[]{131072};
        tVar.f233122n = (q3) ((n) this.f149245d).getValue();
        tVar.f233121m = new q(this, dataRequest, k0Var);
        tVar.f233118j.add(w1.s());
        tVar.f233118j.add("blogapp");
        tVar.f233118j.add("tmessage");
        tVar.f233118j.add("officialaccounts");
        tVar.f233118j.add("service_officialaccounts");
        tVar.f233118j.add("BrandEcsTemplateMsg@fakeuser");
        tVar.f233118j.add("helper_entry");
        tVar.f233118j.add("filehelper");
        tVar.f233118j.add("weixin");
        if (this.f149246e != null) {
            ((d0) ((z) n0.c(z.class))).ma(this.f149246e);
        }
        this.f149246e = ((d0) ((z) n0.c(z.class))).ob(2, tVar);
        return new kotlinx.coroutines.flow.r(k0Var);
    }

    @l0(m.ON_DESTROY)
    public final void destroy() {
        if (this.f149246e != null) {
            ((d0) ((z) n0.c(z.class))).ma(this.f149246e);
        }
        this.f149246e = null;
    }

    @Override // qb3.b
    public void e() {
        if (this.f149246e != null) {
            ((d0) ((z) n0.c(z.class))).ma(this.f149246e);
        }
    }
}
