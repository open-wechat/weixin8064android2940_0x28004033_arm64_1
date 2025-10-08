package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class g7 implements n70.a0 {

    /* renamed from: a */
    public final /* synthetic */ FinderImagePreviewUI f121604a;

    public g7(FinderImagePreviewUI finderImagePreviewUI) {
        this.f121604a = finderImagePreviewUI;
    }

    @Override // n70.a0
    public void a(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        FinderImagePreviewUI finderImagePreviewUI = this.f121604a;
        tw4.u7.i(finderImagePreviewUI, finderImagePreviewUI.getResources().getString(R.string.mrk), R.raw.icons_filled_done);
    }

    @Override // n70.a0
    public void b(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        FinderImagePreviewUI finderImagePreviewUI = this.f121604a;
        tw4.u7.i(finderImagePreviewUI, finderImagePreviewUI.getResources().getString(R.string.mrj), R.raw.icons_filled_close);
    }
}
