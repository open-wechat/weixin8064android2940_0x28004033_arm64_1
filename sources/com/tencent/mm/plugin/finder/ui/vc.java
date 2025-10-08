package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import java.util.LinkedList;
import wq4.q04;

/* loaded from: classes10.dex */
public final class vc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f122183d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q04 f122184e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f122185f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f122186g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ LinkedList f122187h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Canvas f122188i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Bitmap f122189m;

    public vc(FinderSelectCoverUI finderSelectCoverUI, q04 q04Var, int i16, int i17, LinkedList linkedList, Canvas canvas, Bitmap bitmap) {
        this.f122183d = finderSelectCoverUI;
        this.f122184e = q04Var;
        this.f122185f = i16;
        this.f122186g = i17;
        this.f122187h = linkedList;
        this.f122188i = canvas;
        this.f122189m = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y64.b player;
        jb0.v vVar = (jb0.v) bv4.n0.c(jb0.v.class);
        int i16 = FinderSelectCoverUI.H1;
        FinderSelectCoverUI finderSelectCoverUI = this.f122183d;
        xm2.l9 l9VarY6 = finderSelectCoverUI.Y6();
        y64.h hVar = null;
        xm2.p4 p4Var = l9VarY6 instanceof xm2.p4 ? (xm2.p4) l9VarY6 : null;
        if (p4Var != null && (player = p4Var.f425115a.getPlayer()) != null) {
            hVar = ((y64.v) player).f432463f;
        }
        q04 q04Var = this.f122184e;
        int i17 = this.f122185f;
        int i18 = this.f122186g;
        finderSelectCoverUI.R = ((f12.o2) vVar).Ca(q04Var, i17, i18, hVar);
        l65.k kVar = finderSelectCoverUI.R;
        if (kVar != null) {
            kVar.setSize(i17, i18);
        }
        FinderSelectCoverUI finderSelectCoverUI2 = this.f122183d;
        l65.k kVar2 = finderSelectCoverUI2.R;
        if (kVar2 != null) {
            LinkedList linkedList = this.f122187h;
            kVar2.a(linkedList, new uc(linkedList, finderSelectCoverUI2, this.f122184e, this.f122188i, this.f122189m));
        }
    }
}
