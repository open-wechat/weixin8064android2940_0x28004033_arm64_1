package com.tencent.mm.plugin.offline.ui;

import android.graphics.Bitmap;
import tw4.g4;

/* loaded from: classes10.dex */
public class m2 implements s20.e {

    /* renamed from: d */
    public final /* synthetic */ String f143868d;

    /* renamed from: e */
    public final /* synthetic */ g4 f143869e;

    /* renamed from: f */
    public final /* synthetic */ p2 f143870f;

    public m2(p2 p2Var, String str, g4 g4Var) {
        this.f143870f = p2Var;
        this.f143868d = str;
        this.f143869e = g4Var;
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        com.tencent.mm.sdk.platformtools.x3.h(new l2(this, str, bitmap));
    }
}
