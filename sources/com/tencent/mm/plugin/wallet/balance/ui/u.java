package com.tencent.mm.plugin.wallet.balance.ui;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x3;
import tw4.g4;

/* loaded from: classes10.dex */
public class u implements s20.e {

    /* renamed from: d */
    public final /* synthetic */ String f168492d;

    /* renamed from: e */
    public final /* synthetic */ g4 f168493e;

    /* renamed from: f */
    public final /* synthetic */ w f168494f;

    public u(w wVar, String str, g4 g4Var) {
        this.f168494f = wVar;
        this.f168492d = str;
        this.f168493e = g4Var;
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        x3.h(new t(this, str, bitmap));
    }
}
