package com.tencent.mm.plugin.finder.service;

import android.os.PowerManager;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.ui.rj;
import pp2.aa;

/* loaded from: classes8.dex */
public final class j3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f118647d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f118648e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(l3 l3Var, AppCompatActivity appCompatActivity) {
        super(0);
        this.f118647d = l3Var;
        this.f118648e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        rj rjVar;
        l3 l3Var = this.f118647d;
        PowerManager powerManager = (PowerManager) ((oh5.n) l3Var.f118678h).getValue();
        boolean z16 = !(powerManager != null ? powerManager.isInteractive() : true);
        l3Var.f118677g = z16;
        if (z16) {
            AppCompatActivity appCompatActivity = this.f118648e;
            MMFinderUI mMFinderUI = appCompatActivity instanceof MMFinderUI ? (MMFinderUI) appCompatActivity : null;
            if (mMFinderUI != null && (rjVar = mMFinderUI.f121158i) != null) {
                ((fk2.u1) rjVar).a("onScreenOff");
            }
        }
        bv4.m mVarC = bv4.n0.c(aa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((bl2.p) ((aa) mVarC)).f16937f = l3Var.f118677g;
        return oh5.f0.f319900a;
    }
}
