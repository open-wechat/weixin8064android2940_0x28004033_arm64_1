package com.tencent.mm.plugin.finder.storage;

import com.tencent.mm.autogen.events.FinderDraftModifyEvent;
import com.tencent.mm.autogen.events.FinderDraftOpEvent;

/* loaded from: classes2.dex */
public final class g30 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e30 f119698a;

    public g30(e30 e30Var) {
        this.f119698a = e30Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        dl2.m mVarWc = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Wc();
        e30 e30Var = this.f119698a;
        mVarWc.G0(e30Var.field_objectId);
        long j16 = e30Var.field_localId;
        FinderDraftOpEvent finderDraftOpEvent = new FinderDraftOpEvent();
        dl.cb cbVar = finderDraftOpEvent.f51618g;
        cbVar.f212482a = 110;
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
