package com.tencent.mm.plugin.downloader_app.model;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.r4;
import rg0.j1;

/* loaded from: classes9.dex */
public class f0 extends wh1.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f91906a;

    public f0(k0 k0Var) {
        this.f91906a = k0Var;
    }

    @Override // wh1.l
    public boolean a(Context context, BallInfo ballInfo) {
        boolean z16 = r4.M("game_download_float_ball").getBoolean("game_download_first_" + j1.b().j(), true);
        k0 k0Var = this.f91906a;
        String str = k0Var.f91920n.size() > 0 ? (String) k0Var.f91920n.get(0) : "";
        if (z16) {
            td0.a.a().c(str, 7, 0, null, "");
            r4.M("game_download_float_ball").putBoolean("game_download_first_" + j1.b().j(), false);
        }
        return false;
    }

    @Override // wh1.l
    public boolean b(TextView textView, BallInfo ballInfo) {
        textView.post(new e0(this, textView, ballInfo));
        return false;
    }
}
