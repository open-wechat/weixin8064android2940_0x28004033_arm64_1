package com.tencent.mm.plugin.webview.ui.tools.media;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import wq4.gd;

/* loaded from: classes3.dex */
public final class f0 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f175714d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gd f175715e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f175716f;

    public f0(MMActivity mMActivity, gd gdVar, int i16) {
        this.f175714d = mMActivity;
        this.f175715e = gdVar;
        this.f175716f = i16;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        gj4.m mVar;
        gj4.m mVar2;
        gd gdVar = this.f175715e;
        MMActivity mMActivity = this.f175714d;
        if (i17 != -1) {
            tw4.e1.S(mMActivity, mMActivity.getString(R.string.j3u));
            if (!(mMActivity instanceof WebViewUI) || (mVar = ((WebViewUI) mMActivity).f173806x0) == null) {
                return;
            }
            kotlin.jvm.internal.o.d(gdVar);
            mVar.C(gdVar.f399816f, "canceled");
            return;
        }
        tw4.e1.S(mMActivity, mMActivity.getString(R.string.f46532yi));
        if ((mMActivity instanceof WebViewUI) && (mVar2 = ((WebViewUI) mMActivity).f173806x0) != null) {
            kotlin.jvm.internal.o.d(gdVar);
            mVar2.C(gdVar.f399816f, oa.b.SUCCESS);
        }
        x0 x0Var = y0.f175772k;
        kotlin.jvm.internal.o.d(gdVar);
        String videoVid = gdVar.f399816f;
        kotlin.jvm.internal.o.f(videoVid, "videoVid");
        kotlin.jvm.internal.o.d(gdVar);
        String mpUrl = gdVar.f399814d;
        kotlin.jvm.internal.o.f(mpUrl, "mpUrl");
        x0Var.d(2, 101, videoVid, mpUrl, 0, this.f175716f);
    }
}
