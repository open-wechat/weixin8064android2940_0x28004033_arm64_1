package com.tencent.mm.plugin.textstatus.ui;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public final class w9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f164422d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164423e;

    public w9(Bitmap bitmap, TextStatusEditActivity textStatusEditActivity) {
        this.f164422d = bitmap;
        this.f164423e = textStatusEditActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap = this.f164422d;
        int width = bitmap.getWidth();
        TextStatusEditActivity textStatusEditActivity = this.f164423e;
        if (width != 0) {
            h7 h7Var = TextStatusEditActivity.f163629p2;
            if (textStatusEditActivity.h7().getWidth() != 0) {
                float height = bitmap.getHeight() / bitmap.getWidth();
                float height2 = textStatusEditActivity.h7().getHeight() / textStatusEditActivity.h7().getWidth();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "setForegroundPic vpic post end " + bitmap.getWidth() + ' ' + bitmap.getHeight() + ' ' + height + ' ' + textStatusEditActivity.h7().getWidth() + ' ' + textStatusEditActivity.h7().getHeight() + ' ' + height2, null);
                if (height > height2) {
                    textStatusEditActivity.A7(bitmap);
                    return;
                }
            }
        }
        StringBuilder sb6 = new StringBuilder("setForegroundPic vpic post end ");
        sb6.append(bitmap.getWidth());
        sb6.append(' ');
        sb6.append(bitmap.getHeight());
        sb6.append(' ');
        h7 h7Var2 = TextStatusEditActivity.f163629p2;
        sb6.append(textStatusEditActivity.h7().getWidth());
        sb6.append(' ');
        sb6.append(textStatusEditActivity.h7().getHeight());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", sb6.toString(), null);
        o65.d dVar = new o65.d();
        dVar.b(bitmap);
        int width2 = textStatusEditActivity.h7().getWidth();
        int height3 = textStatusEditActivity.h7().getHeight();
        dVar.f316905b = width2;
        dVar.f316906c = height3;
        dVar.f316908e.f316957b.d();
        dVar.a(new v9(textStatusEditActivity));
    }
}
