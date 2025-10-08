package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class ve implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderSelfQRCodeUI f122192a;

    public ve(FinderSelfQRCodeUI finderSelfQRCodeUI) {
        this.f122192a = finderSelfQRCodeUI;
    }

    @Override // n70.a0
    public void a(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        FinderSelfQRCodeUI finderSelfQRCodeUI = this.f122192a;
        co.a.makeText(finderSelfQRCodeUI, finderSelfQRCodeUI.getString(R.string.f48145g00, destPath), 1).show();
    }

    @Override // n70.a0
    public void b(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        FinderSelfQRCodeUI finderSelfQRCodeUI = this.f122192a;
        co.a.makeText(finderSelfQRCodeUI, finderSelfQRCodeUI.getString(R.string.i87), 1).show();
    }
}
