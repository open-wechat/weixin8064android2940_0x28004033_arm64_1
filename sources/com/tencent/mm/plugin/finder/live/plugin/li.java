package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import java.util.LinkedList;
import wq4.py2;
import wq4.zp2;

/* loaded from: classes13.dex */
public final class li extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ni f107332d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zp2 f107333e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li(ni niVar, zp2 zp2Var) {
        super(0);
        this.f107332d = niVar;
        this.f107333e = zp2Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        LinkedList list = this.f107333e.getList(0);
        py2 py2Var = list != null ? (py2) ph5.n0.X(list) : null;
        ni niVar = this.f107332d;
        niVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGameWelfareTaskBubblePlugin", "#updateGiftInfo", null);
        p62.k3 k3Var = niVar.f107569p;
        if (k3Var != null) {
            ((p62.o3) k3Var).f(py2Var, false);
        }
        return oh5.f0.f319900a;
    }
}
