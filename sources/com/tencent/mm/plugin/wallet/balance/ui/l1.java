package com.tencent.mm.plugin.wallet.balance.ui;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x3;
import tw4.g4;

/* loaded from: classes10.dex */
public class l1 implements s20.e {

    /* renamed from: d */
    public final /* synthetic */ String f167888d;

    /* renamed from: e */
    public final /* synthetic */ g4 f167889e;

    /* renamed from: f */
    public final /* synthetic */ n1 f167890f;

    public l1(n1 n1Var, String str, g4 g4Var) {
        this.f167890f = n1Var;
        this.f167888d = str;
        this.f167889e = g4Var;
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        x3.h(new k1(this, str, bitmap));
    }
}
