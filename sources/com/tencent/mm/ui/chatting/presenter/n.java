package com.tencent.mm.ui.chatting.presenter;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;

/* loaded from: classes7.dex */
public class n implements m50.j {

    /* renamed from: d, reason: collision with root package name */
    public String f189962d = "";

    /* renamed from: e, reason: collision with root package name */
    public final e4 f189963e = new e4(rg0.j1.e().a(), (d4) new m(this), false);

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f189964f;

    public n(s sVar) {
        this.f189964f = sVar;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseHistoryListPresenter", "onSearchEditTextReady", null);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String str) {
        if (this.f189962d.equals(str)) {
            return;
        }
        this.f189962d = str;
        e4 e4Var = this.f189963e;
        e4Var.d();
        e4Var.c(500L, 500L);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void T2() {
        ox4.f fVar = this.f189964f.f189997f;
        if (fVar != null) {
            fVar.onFinish();
        }
    }

    @Override // m50.j
    public void g6() {
    }

    @Override // m50.j
    public void h2(boolean z16, String[] strArr, long j16, int i16) {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        return false;
    }

    @Override // m50.j
    public void y2() {
    }
}
