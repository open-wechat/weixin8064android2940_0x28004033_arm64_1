package com.tencent.mm.plugin.finder.storage;

import android.database.Cursor;
import com.tencent.mm.autogen.events.FinderDraftModifyEvent;
import com.tencent.mm.autogen.events.FinderDraftOpEvent;

/* loaded from: classes2.dex */
public final class h30 {

    /* renamed from: a, reason: collision with root package name */
    public static final h30 f119748a = new h30();

    public final e30 a(long j16) {
        e30 e30VarB = b(j16);
        if (e30VarB != null && e30VarB.field_objectId != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderDraftLogic", "deleteRemoteDraft localId:" + j16 + ", objectId:" + e30VarB.field_objectId, null);
            new g32.x(e30VarB.field_objectId, e30VarB.y0().getUserName()).j().K(new f30(e30VarB, j16));
        }
        return e30VarB;
    }

    public final e30 b(long j16) {
        e30 e30Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderDraftLogic", "deleteLocalDraft localId:" + j16, null);
        dl2.m mVarWc = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Wc();
        Cursor cursorA = mVarWc.f214855i.a("SELECT * FROM FinderDraftItem  WHERE " + mVarWc.f214850d + ".localId=" + j16, null, 2);
        if (cursorA.moveToFirst()) {
            e30Var = new e30();
            e30Var.convertFrom(cursorA);
            cursorA.close();
        } else {
            cursorA.close();
        }
        dl2.m.x0(((dz0.w6) bv4.n0.c(dz0.w6.class)).Wc(), j16, false, 2, null);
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
        return e30Var;
    }
}
