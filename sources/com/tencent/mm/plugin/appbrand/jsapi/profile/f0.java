package com.tencent.mm.plugin.appbrand.jsapi.profile;

import bv4.n0;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import nt0.y7;
import r53.i3;
import rg0.j1;

/* loaded from: classes.dex */
public final class f0 implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f77905a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ProfileResult f77906b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r3 f77907c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f77908d;

    public f0(h0 h0Var, ProfileResult profileResult, r3 r3Var, int i16) {
        this.f77905a = h0Var;
        this.f77906b = profileResult;
        this.f77907c = r3Var;
        this.f77908d = i16;
    }

    @Override // nt0.y7
    public final void a(String str, boolean z16) {
        h0 h0Var = this.f77905a;
        MMActivity activityContext = h0Var.getActivityContext();
        ProfileResult profileResult = this.f77906b;
        if (activityContext == null) {
            m2.s("ProfileTask", "handleRequest, getNow callback, context has already been detached!", null);
            profileResult.f77881d = 0;
            h0Var.finishProcess(profileResult);
            return;
        }
        r3 r3Var = this.f77907c;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
            d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().g0(str);
            z16 = false;
        } else {
            str = d3VarN.h1();
        }
        if (!z16) {
            m2.s("ProfileTask", "handleRequest, getNow callback fail", null);
            profileResult.f77881d = 0;
            h0Var.finishProcess(profileResult);
            return;
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.c0) n0.c(rt.c0.class))).getClass();
        com.tencent.mm.modelavatar.g.f(str, 3);
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) n0.c(rt.a0.class))).getClass();
        b1.aa().j(str);
        kotlin.jvm.internal.o.d(d3VarN);
        if (d3VarN.o2()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, d3VarN.h1() + ',' + this.f77908d);
            profileResult.f77882e = profileResult.f77882e | 1;
        }
        if (d3VarN.u2()) {
            profileResult.f77882e |= 2;
        }
        profileResult.f77881d = 1;
        h0Var.finishProcess(profileResult);
    }
}
