package com.tencent.mm.plugin.textstatus.ui;

import android.graphics.Bitmap;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class b8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f163805d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f163806e;

    public b8(String str, TextStatusEditActivity textStatusEditActivity) {
        this.f163805d = str;
        this.f163806e = textStatusEditActivity;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapB = s54.w.b(this.f163805d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "handleFileLocal decodeImg bitmap:" + bitmapB, null);
        h7 h7Var = TextStatusEditActivity.f163629p2;
        TextStatusEditActivity textStatusEditActivity = this.f163806e;
        textStatusEditActivity.getClass();
        if (bitmapB != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "setForegroundPic vpic post start " + bitmapB + " true", null);
            textStatusEditActivity.h7().post(new w9(bitmapB, textStatusEditActivity));
        }
    }
}
