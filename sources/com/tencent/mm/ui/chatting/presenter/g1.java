package com.tencent.mm.ui.chatting.presenter;

import android.os.Bundle;
import com.tencent.mm.ui.chatting.gallery.MediaHistoryGalleryUI;

/* loaded from: classes7.dex */
public class g1 implements rn0.i1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f189913d;

    public g1(h1 h1Var) {
        this.f189913d = h1Var;
    }

    @Override // rn0.i1
    public boolean C3() {
        return false;
    }

    @Override // rn0.i1
    public void d2(rn0.h1 h1Var) {
        if (h1Var == rn0.h1.del) {
            h1 h1Var2 = this.f189913d;
            h1Var2.f189924f.f190016e.removeAll(h1Var2.f189923e);
        }
    }

    @Override // rn0.i1
    public void o6(rn0.h1 h1Var) {
    }

    @Override // rn0.i1
    public boolean w1() {
        return false;
    }

    @Override // rn0.i1
    public boolean x6() {
        return true;
    }

    @Override // rn0.i1
    public void z1(Bundle bundle) {
    }

    @Override // rn0.i1
    public void z6(rn0.h1 h1Var) {
        ox4.d dVar;
        Thread threadCurrentThread = Thread.currentThread();
        h1 h1Var2 = this.f189913d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryGalleryPresenter", "[requestExitSelectedMode] %s del size:%s job:%s", threadCurrentThread, Integer.valueOf(h1Var2.f189923e.size()), h1Var);
        if (h1Var != rn0.h1.del || (dVar = h1Var2.f189924f.f190015d) == null) {
            return;
        }
        ((MediaHistoryGalleryUI) dVar).O6();
    }
}
