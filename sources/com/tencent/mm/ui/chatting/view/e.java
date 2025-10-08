package com.tencent.mm.ui.chatting.view;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FoldableCellLayout f190337d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f190338e;

    public e(FoldableCellLayout foldableCellLayout, di5.a aVar) {
        this.f190337d = foldableCellLayout;
        this.f190338e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FoldableCellLayout foldableCellLayout = this.f190337d;
        if (!foldableCellLayout.f190281h || foldableCellLayout.f190282i) {
            return;
        }
        m2.j(foldableCellLayout.f190277d, "reset anim params by post delay", null);
        foldableCellLayout.f190288r.clear();
        foldableCellLayout.f190289s.clear();
        foldableCellLayout.f190281h = false;
        foldableCellLayout.f190282i = true;
        di5.a aVar = this.f190338e;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
