package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes9.dex */
public final class fh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kh f100862d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh(kh khVar) {
        super(0);
        this.f100862d = khVar;
    }

    @Override // di5.a
    public Object invoke() {
        wh whVar;
        MMActivity mMActivity;
        String strE;
        kh khVar = this.f100862d;
        return (khVar.f101327d != 1 || (whVar = khVar.f101333m) == null || (mMActivity = whVar.f105125g) == null || (strE = np2.c.e(mMActivity)) == null) ? "" : strE;
    }
}
