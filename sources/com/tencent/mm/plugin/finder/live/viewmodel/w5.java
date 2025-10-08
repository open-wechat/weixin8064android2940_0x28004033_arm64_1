package com.tencent.mm.plugin.finder.live.viewmodel;

/* loaded from: classes9.dex */
public final class w5 implements com.tencent.mm.ui.widget.dialog.e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f111020a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f111021b;

    public w5(di5.l lVar, kotlin.jvm.internal.c0 c0Var) {
        this.f111020a = lVar;
        this.f111021b = c0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.e2
    public final void onDismiss() {
        this.f111020a.invoke(Boolean.valueOf(this.f111021b.f292771d));
    }
}
