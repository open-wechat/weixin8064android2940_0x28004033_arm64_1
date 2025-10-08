package com.tencent.mm.plugin.finder.storage;

import com.tencent.mm.autogen.events.FinderDraftModifyEvent;
import com.tencent.mm.autogen.events.FinderDraftOpEvent;

/* loaded from: classes2.dex */
public final class f30 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ e30 f119617a;

    /* renamed from: b */
    public final /* synthetic */ long f119618b;

    public f30(e30 e30Var, long j16) {
        this.f119617a = e30Var;
        this.f119618b = j16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).Wc().G0(this.f119617a.field_objectId);
        FinderDraftOpEvent finderDraftOpEvent = new FinderDraftOpEvent();
        dl.cb cbVar = finderDraftOpEvent.f51618g;
        cbVar.f212482a = 110;
        long j16 = this.f119618b;
        cbVar.f212483b = j16;
        finderDraftOpEvent.e();
        FinderDraftModifyEvent finderDraftModifyEvent = new FinderDraftModifyEvent();
        dl.bb bbVar = finderDraftModifyEvent.f51617g;
        bbVar.f212411a = j16;
        bbVar.f212412b = 2;
        finderDraftModifyEvent.e();
        return oh5.f0.f319900a;
    }
}
