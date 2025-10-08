package com.tencent.mm.plugin.finder.profile.uic;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.FinderDraftOpEvent;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.plugin.finder.storage.h30;
import com.tencent.wcdb.core.Table;

/* loaded from: classes2.dex */
public final class f3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.k0 f116747d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h3 f116748e;

    public f3(sf2.k0 k0Var, h3 h3Var) {
        this.f116747d = k0Var;
        this.f116748e = h3Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1001) {
            sf2.k0 k0Var = this.f116747d;
            boolean zD0 = k0Var.f355439d.D0();
            e30 e30Var = k0Var.f355439d;
            if (!zD0) {
                long j16 = e30Var.field_localId;
                h30.f119748a.a(j16);
                String strT = ah0.v.t(j16);
                AppCompatActivity activity = this.f116748e.getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(g4.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                g4.P3((g4) c1VarA, "draftdelete", 1, strT, 0, null, 24, null);
                return;
            }
            long j17 = e30Var.field_localId;
            bv4.m mVarC = bv4.n0.c(ap.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            String strT2 = ah0.v.t(j17);
            eo5.p pVar = eo5.p.f222559a;
            try {
                ((Table) ((oh5.n) eo5.p.f222573o).getValue()).deleteObjects(ad0.b.f2463c.eq(strT2));
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.WCFinderWCDB", "deleteFinderAsyncAIGCDraftItem fail", null);
            }
            FinderDraftOpEvent finderDraftOpEvent = new FinderDraftOpEvent();
            dl.cb cbVar = finderDraftOpEvent.f51618g;
            cbVar.f212482a = 110;
            cbVar.f212483b = j17;
            finderDraftOpEvent.e();
        }
    }
}
