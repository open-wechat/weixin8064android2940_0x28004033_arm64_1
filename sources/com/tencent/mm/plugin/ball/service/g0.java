package com.tencent.mm.plugin.ball.service;

import android.util.SparseArray;
import com.tencent.mm.plugin.ball.model.BallInfo;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes13.dex */
public class g0 implements ji1.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BallInfo f87737a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zh1.c0 f87738b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f87739c;

    public g0(s sVar, BallInfo ballInfo, zh1.c0 c0Var) {
        this.f87739c = sVar;
        this.f87737a = ballInfo;
        this.f87738b = c0Var;
    }

    @Override // ji1.k0
    public void c(ji1.j0 j0Var) {
        SparseArray sparseArray = this.f87739c.f87806e;
        Set set = (Set) sparseArray.get(this.f87737a.f87634d);
        if (ji1.w.a(set)) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((ji1.i0) it.next()).c(j0Var);
            }
        }
        Set set2 = (Set) sparseArray.get(0);
        if (ji1.w.a(set2)) {
            Iterator it5 = set2.iterator();
            while (it5.hasNext()) {
                ((ji1.i0) it5.next()).c(j0Var);
            }
        }
        if (j0Var.h()) {
            ah0.v.W(new f0(this));
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallService", "no float window permission", null);
        }
    }
}
