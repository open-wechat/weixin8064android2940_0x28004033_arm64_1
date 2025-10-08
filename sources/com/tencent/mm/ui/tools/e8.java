package com.tencent.mm.ui.tools;

import android.content.DialogInterface;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class e8 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShareImgUI f197107d;

    public e8(ShareImgUI shareImgUI) {
        this.f197107d = shareImgUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        ShareImgUI shareImgUI = this.f197107d;
        Iterator it = shareImgUI.f196912h.iterator();
        while (it.hasNext()) {
            rg0.j1.d().d((com.tencent.mm.modelbase.n1) it.next());
        }
        shareImgUI.finish();
    }
}
