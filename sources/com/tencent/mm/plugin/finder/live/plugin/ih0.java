package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class ih0 implements sh0.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ oh0 f107006a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f107007b;

    public ih0(oh0 oh0Var, di5.l lVar) {
        this.f107006a = oh0Var;
        this.f107007b = lVar;
    }

    @Override // sh0.i
    public void callback(int i16, Bundle bundle) {
        di5.l lVar = this.f107007b;
        oh0 oh0Var = this.f107006a;
        if (i16 >= 0) {
            oh0Var.getClass();
            lVar.invoke(Boolean.TRUE);
        } else {
            oh0Var.getClass();
            lVar.invoke(Boolean.FALSE);
        }
    }
}
