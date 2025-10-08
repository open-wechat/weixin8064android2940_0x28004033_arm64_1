package com.tencent.mm.ui.chatting.atsomeone;

import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.q3;
import es2.z;
import fs2.t;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.flow.r;
import nt0.w1;
import oh5.g;
import oh5.h;
import oh5.n;
import pb3.v0;
import us4.i;
import zk5.k0;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\nB\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0004\b\b\u0010\tJ\b\u0010\u0006\u001a\u00020\u0005H\u0007\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/ui/chatting/atsomeone/AtSomeoneSearchDataSource;", "Lqb3/b;", "Lcom/tencent/mm/ui/chatting/atsomeone/b;", "", "Landroidx/lifecycle/x;", "Loh5/f0;", "destroy", "chatroom", "<init>", "(Ljava/lang/String;)V", "com/tencent/mm/ui/chatting/atsomeone/c", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class AtSomeoneSearchDataSource extends qb3.b implements x {

    /* renamed from: d */
    public final String f186827d;

    /* renamed from: e */
    public final g f186828e;

    /* renamed from: f */
    public fs2.c f186829f;

    public AtSomeoneSearchDataSource(String chatroom) {
        o.g(chatroom, "chatroom");
        this.f186827d = chatroom;
        this.f186828e = h.a(d.f186841d);
    }

    @Override // qb3.b
    public j d(i scope, v0 dataRequest) {
        o.g(scope, "scope");
        o.g(dataRequest, "dataRequest");
        k0 k0Var = new k0();
        t tVar = new t();
        tVar.f233112d = this.f186827d;
        tVar.f233111c = (String) dataRequest.f326491e;
        tVar.f233110b = 12;
        tVar.f233122n = (q3) ((n) this.f186828e).getValue();
        tVar.f233121m = new c(this, dataRequest, k0Var);
        tVar.f233118j.add(w1.s());
        if (this.f186829f != null) {
            ((d0) ((z) n0.c(z.class))).ma(this.f186829f);
        }
        this.f186829f = ((d0) ((z) n0.c(z.class))).ob(2, tVar);
        return new r(k0Var);
    }

    @l0(m.ON_DESTROY)
    public final void destroy() {
        if (this.f186829f != null) {
            ((d0) ((z) n0.c(z.class))).ma(this.f186829f);
        }
        this.f186829f = null;
    }

    @Override // qb3.b
    public void e() {
        if (this.f186829f != null) {
            ((d0) ((z) n0.c(z.class))).ma(this.f186829f);
        }
    }
}
