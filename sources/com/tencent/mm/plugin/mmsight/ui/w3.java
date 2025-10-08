package com.tencent.mm.plugin.mmsight.ui;

import android.graphics.Bitmap;
import java.io.IOException;
import vj.s7;

/* loaded from: classes3.dex */
public class w3 implements s7 {
    public w3(TestVideoEditUI testVideoEditUI) {
    }

    @Override // vj.s7
    public void a(Exception exc) {
    }

    @Override // vj.s7
    public void b(Bitmap bitmap, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TestVideoEditUI", "[onSuccess] w:%s h:%s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
        try {
            com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.PNG, vj0.b.l() + String.format("%s%d.%s", "wx_photo_edit_", Long.valueOf(System.currentTimeMillis()), "png"), true);
        } catch (IOException unused) {
        }
    }
}
