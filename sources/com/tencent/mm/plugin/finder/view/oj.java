package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.autogen.events.FinderTagClickEvent;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class oj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTagView f124747d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f124748e;

    public oj(FinderTagView finderTagView, kotlin.jvm.internal.f0 f0Var) {
        this.f124747d = finderTagView;
        this.f124748e = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderTagView finderTagView = this.f124747d;
        Object obj = finderTagView.getTagData().getList(0).get(this.f124748e.f292775d);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        vr2 vr2Var = (vr2) obj;
        finderTagView.tagClickMap.put(Long.valueOf(vr2Var.getLong(1)), 1);
        FinderTagClickEvent finderTagClickEvent = new FinderTagClickEvent();
        finderTagClickEvent.f51676g.f213269a = vr2Var;
        finderTagClickEvent.e();
    }
}
