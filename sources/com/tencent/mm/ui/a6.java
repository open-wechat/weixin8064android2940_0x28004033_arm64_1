package com.tencent.mm.ui;

/* loaded from: classes9.dex */
public final class a6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b6 f185528d;

    /* renamed from: e */
    public final /* synthetic */ TopStoryIconViewTipPreference f185529e;

    public a6(b6 b6Var, TopStoryIconViewTipPreference topStoryIconViewTipPreference) {
        this.f185528d = b6Var;
        this.f185529e = topStoryIconViewTipPreference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f185528d.d(this.f185529e);
    }
}
