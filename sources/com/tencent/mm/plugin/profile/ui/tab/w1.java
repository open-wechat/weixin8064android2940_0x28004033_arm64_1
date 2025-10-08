package com.tencent.mm.plugin.profile.ui.tab;

import android.content.Intent;
import wq4.gc3;

/* loaded from: classes8.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f145465d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gc3 f145466e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(v2 v2Var, gc3 gc3Var) {
        super(1);
        this.f145465d = v2Var;
        this.f145466e = gc3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        v2 v2Var = this.f145465d;
        com.tencent.mm.storage.d3 d3Var = v2Var.f145398f;
        String strH1 = d3Var != null ? d3Var.h1() : null;
        v vVar = v2Var.f145396d;
        int i16 = vVar.f145383v;
        long j16 = vVar.D;
        Intent intent = v2Var.f145397e.getIntent();
        boolean zG = vVar.g();
        gc3 gc3Var = this.f145466e;
        fg3.g.c(strH1, iIntValue, i16, j16, intent, zG ? 1 : 0, gc3Var != null ? gc3Var.f399790f : null, null);
        return oh5.f0.f319900a;
    }
}
