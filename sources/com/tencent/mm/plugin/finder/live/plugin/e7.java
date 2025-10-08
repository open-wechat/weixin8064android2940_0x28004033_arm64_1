package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.live.core.view.LivePreviewView;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class e7 implements n92.c {

    /* renamed from: a */
    public final /* synthetic */ q7 f106475a;

    /* renamed from: b */
    public final /* synthetic */ ViewGroup f106476b;

    public e7(q7 q7Var, ViewGroup viewGroup) {
        this.f106475a = q7Var;
        this.f106476b = viewGroup;
    }

    @Override // n92.c
    public i a() {
        return this.f106475a;
    }

    @Override // n92.c
    public n92.b b() {
        return (n92.b) getController(r82.o2.class);
    }

    @Override // n92.c
    public void c(qb2.m battleData, di5.l lVar) {
        kotlin.jvm.internal.o.g(battleData, "battleData");
        q7.t1(this.f106475a, battleData, lVar);
    }

    @Override // n92.c
    public LiveRoomController getController(Class modelClass) {
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        return this.f106475a.T0(modelClass);
    }

    @Override // n92.c
    public ei0.v0 h() {
        return this.f106475a.Y0();
    }

    @Override // n92.c
    public boolean i() {
        return this.f106475a.A;
    }

    @Override // n92.c
    public void j() {
        ViewGroup viewGroup = this.f106476b;
        viewGroup.setBackground(viewGroup.getContext().getResources().getDrawable(R.color.w5));
        LiveBottomSheetPanel liveBottomSheetPanel = this.f106475a.f107936t;
        liveBottomSheetPanel.animate().translationY(0.0f);
        liveBottomSheetPanel.f();
    }

    @Override // n92.c
    public void k(int i16) throws Resources.NotFoundException {
        ya2.v vVar;
        q7 q7Var = this.f106475a;
        if (!((zd2.x0) q7Var.P0(zd2.x0.class)).S3()) {
            long j16 = i16;
            Iterator it = q7Var.M.f318653d.iterator();
            while (it.hasNext()) {
                ((com.tencent.mm.plugin.finder.live.view.j2) it.next()).h(j16);
            }
            return;
        }
        ya2.y yVarB1 = q7Var.B1();
        if (yVarB1 == null || (vVar = yVarB1.f433445v) == null) {
            return;
        }
        long j17 = i16;
        ya2.y yVar = vVar.f433430a;
        if (yVar.o()) {
            yVar.w().p(j17);
        }
    }

    @Override // n92.c
    public aj0.c l() {
        return this.f106475a.f107932p;
    }

    @Override // n92.c
    public tb2.e m() {
        return this.f106475a.S0();
    }

    @Override // n92.c
    public void n() {
        this.f106476b.setBackground(null);
        this.f106475a.D1();
    }

    @Override // n92.c
    public LivePreviewView o() {
        View viewFindViewById = this.f106476b.getRootView().findViewById(R.id.icy);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (LivePreviewView) viewFindViewById;
    }

    @Override // n92.c
    public qb2.dd p() {
        return this.f106475a.V0();
    }
}
