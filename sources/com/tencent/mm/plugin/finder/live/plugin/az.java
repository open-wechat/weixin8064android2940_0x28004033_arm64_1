package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.View;
import wq4.th1;

/* loaded from: classes3.dex */
public final class az extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cz f106033d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f106034e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ th1 f106035f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az(cz czVar, di5.l lVar, th1 th1Var) {
        super(0);
        this.f106033d = czVar;
        this.f106034e = lVar;
        this.f106035f = th1Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        di5.l lVar;
        cz czVar = this.f106033d;
        com.tencent.mm.plugin.finder.live.widget.zm zmVar = czVar.E;
        View view = zmVar.N1;
        if (view != null && (lVar = zmVar.M) != null) {
            lVar.invoke(view);
        }
        czVar.x1();
        this.f106034e.invoke(this.f106035f);
        czVar.E.getClass();
        return oh5.f0.f319900a;
    }
}
